import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList; // used to store the items in each room
/**
* This class is part of the "Wyrmageddon" application. 
 * "Wyrmageddon" is a very simple, text based adventure game.
 * 
 * Rooms define areas within the game which the player character can move between using the go command, alognside north, east
 * south or west. Some areas may be blocked off and one room acts asa teleporter. Rooms have their own items within them.
 * 
 * */

public class Room {
    private String description; // the description of the room, like "a dark cave"
    private HashMap<String, Room> exits; // stores the exits of this room, like north, south, etc.
    private ArrayList<Item> items; // list to hold all the items in this room
    private String name; //holds the name of the room
    private HashMap<String, Trader> traders; // field to store traders

    /**
     * Create a room described "description". Initially, it has
     * no exits. "description" is something like "a kitchen" or
     * "an open court yard".
     * @param description The room's description.
     */
    
    //create rooms with a name and description
    public Room(String name, String description) {
        this.description = description;
        this.name = name;
        exits = new HashMap<>(); // initializes the exits map
        items = new ArrayList<>(); // initializes the items list
        this.traders = new HashMap<>(); // initialize traders
    }

    /**
     * Define an exit from this room.
     * @param direction The direction of the exit.
     * @param neighbor  The room to which the exit leads.
     */
    public void setExit(String direction, Room neighbor) {
        exits.put(direction, neighbor); // adds the neighboring room to the exits map
    }
    
    public String getName(){
        return name;
    }
    
    // adds an item to the room's list of items
    public void addItem(Item item) {
        items.add(item); // puts the item into the room's inventory
    }

    // finds an item in the room by its name
    public Item getItem(String itemName) {
        for (Item item : items) { // loops through all the items in the room
            if (item.getName().equals(itemName)) {
                return item; // return the matching item
            }
        }
        return null; // return null if no item matches the name
    }

    // removes an item from the room and returns it
    public Item removeItem(String itemName) {
        Item itemToRemove = getItem(itemName); // find the item first
        if (itemToRemove != null) {
            items.remove(itemToRemove); // remove it from the list
        }
        return itemToRemove; // return the item or null if it wasn't found
    }

    /**
     * @return The short description of the room
     * (the one that was defined in the constructor).
     */
    public String getShortDescription() {
        return description;
    }

    /**
     * Return a description of the room in the form:
     *     You are in the kitchen.
     *     Exits: north west
     * @return A long description of this room
     */
    public String getLongDescription() {
        return "You are " + description + ".\n" + getExitString() + "\n" + getItemString() + "\n" + getTraderString() +"\n";
    }
    
    
    // creates a string that lists all items in the room
    private String getItemString() {
        if (items.isEmpty()) {
            return "There are no items here."; // nothing in the room
        }
        StringBuilder itemString = new StringBuilder("Items in this room:");
        for (Item item : items) {
            itemString.append(" ").append(item.getName()).append(", "); // adds each item to the string
        }
        return itemString.toString(); // returns the final list of items
    }
    
    // creates a string that lists all traders in the room
    private String getTraderString() {
        if (traders.isEmpty()) {
            return "There is no one to talk to."; // no traders in the room
        }
        StringBuilder traderString = new StringBuilder("You see:");
        for (Trader trader : traders.values()) {
            traderString.append("\n- ").append(trader.getName())
                        .append(": ").append(trader.getDescription()); // add each trader and their description
        }
        return traderString.toString(); // returns the list of traders, should be only one
    }
    
    
    /**
     * Return a string describing the room's exits, for example
     * "Exits: north west".
     * @return Details of the room's exits.
     */
    private String getExitString() {
        String returnString = "Exits:";
        Set<String> keys = exits.keySet();
        for (String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * Return the room that is reached if we go from this room in direction
     * "direction". If there is no room in that direction, return null.
     * @param direction The exit's direction.
     * @return The room in the given direction.
     */
    public Room getExit(String direction) {
        return exits.get(direction);
    }
    
    public void addTrader(Trader trader) {
        traders.put(trader.getName(), trader); // add a trader by name
    }

    public Trader getTrader(String name) {
        return traders.get(name); // get a trader by name
    }

    
}

