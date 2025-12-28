
/**
 * This class is part of the "Wyrmageddon" application. 
 * "Wyrmageddon" is a very simple, text based adventure game.
 * 
 * An item is a tool that the player character can 'pick up' and potentially use at
 * certian spots of the game, to advance.
 */ 


   /**
     * Constructor for objects of class Items
     */
public class Item {
    private String name;        // the name of the item, like "bomb" or "potion"
    private String description; // a short description of what the item is
    private int weight;         // how heavy the item is, in case we want to limit the player's inventory
    private boolean pickable;   // this checks if the item can be picked up and added to the inventory in the first place

    // constructor to set up the item with a name, description, pickable-ness, and weight
    public Item(String name, String description, int weight, boolean pickable) {
        this.name = name;
        this.description = description;
        this.weight = weight;
        this.pickable = pickable;
    }

    // this method just returns the description of the item, so we can tell the player more about it
    public String getDescription() {
        return description;
    }
    
    // this method returns the name of the item
    public String getName() {
        return name;
    }

    // returns the weight of the item, so we can track how heavy it is
    public int getWeight() {
        return weight;
    }
    
    //checks if the item can be picked up or not
    public boolean getPickable() {
        return pickable;
    }

}
 
