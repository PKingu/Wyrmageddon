/**
 * This class is part of the "Wyrmageddon" application. 
 * "Wyrmageddon" is a very simple, text based adventure game.  
 * You are a hero, tasked with saving a village from an evil wyrm/dragon 
 * 
 *  To play this game, create an instance of this class and call the "play"
 *  method.
 * 
 *  This main class creates and initialises all the others: it creates all
 *  rooms, creates the parser and starts the game.  It also evaluates and
 *  executes the commands that the parser returns.
 
 */
    
import java.util.Stack;

public class Game {
    private Parser parser;
    private Room currentRoom;
    private Inventory playerInventory; // this holds the player's items
    private boolean gameEnded; // flag to track if the game ended through brining explosive to dragon 
    private Stack<Room> roomHistory; // stack to track visited rooms in a FILO format

    // constructor that initializes the game and sets up rooms and inventory
    public Game() {
        createRooms(); // create all the rooms in the game
        parser = new Parser(); // initialize the parser to handle player input
        playerInventory = new Inventory(10); // set player's inventory with a max weight of 10
        roomHistory = new Stack<>(); // initialize the room history stack
        gameEnded = false; // game hasn't ended initially
    }

    // method to create the rooms, add items to them, and set the exits between them
    private void createRooms() {
        // defining the rooms in the game world
        Room ground, foot, grave, leg, neck, gut, head;

        // initializing rooms with their names and descriptions
        ground = new Room("ground", "on the solid floor beside the wicked beast, slay it and protect the people!");
        foot = new Room("foot", "the foot-base of the wyrm’s colossal frame");
        grave = new Room("grave", "a somber, mysterious graveyard with ancient history.");
        leg = new Room("leg", "a steep climb up the wyrm’s leg, with treacherous footing");
        neck = new Room("neck", "a critical crossroads on your journey, a neck filled with tension.");
        gut = new Room("gut", "a glowing, otherworldly chamber filled with a strange digestive stench.");
        head = new Room("head", "the fiery, fearsome head of the dragon, with a gaping scar exposed atop her visage");

        // adding items to each room (these items will be collectible by the player, aside from two test items, excalibur and dragonslayer)
        gut.addItem(new Item("rope", "a sturdy rope to help you climb \n", 8, true));
        grave.addItem(new Item("excalibur", "you will never see this description if you play sincerly \n", 0, false));
        foot.addItem(new Item("dragonslayer", "haha your pockets will always be too small, you will never see this \n", 16, true));
        leg.addItem(new Item("teapot", "a teapot that unfortunately has no brew in it \n", 4, true));
        gut.addItem(new Item("scroll", "it reads: 'Why don't Skeletons fight eachother... THEY HAVE NO GUTS!!!' \n", 5, true));
        

        // setting the exits between rooms (the direction to move in)
        ground.setExit("east", grave);
        ground.setExit("north", foot);
        foot.setExit("south", ground);
        foot.setExit("north", leg);
        grave.setExit("west", ground);
        leg.setExit("south", foot);
        leg.setExit("north", neck);
        neck.setExit("south", leg);
        neck.setExit("west", gut);
        neck.setExit("east", head);
        gut.setExit("east", neck);
        head.setExit("west", neck);

        // starting room is the 'ground' room
        currentRoom = ground;
        
        // create items for trades
        Item flower = new Item("flower", "a beautiful but oddly heavy flower", 5, true);
        Item satchel = new Item("satchel", "a satchel full of magic, it has already engulfed you and permanently increased your carry size", 0, true);
        Item bomb = new Item("bomb", "a device with an ominous ticking sound",3, true);
        Item trophy = new Item("trophy", "though you may never see this, it is a sign of your triumph, young hero", 0, true);
        
        // add traders to specific rooms
        foot.addTrader(new Trader("merchant", "a wandering 'merchant' appears, seemingly to riddle you", "I begin with T, end with T, and am full of T. What am I? \n", "teapot", flower, false));
        grave.addTrader(new Trader("ghost", "an ancient, eerie gravestone with strange engravings, perhaps a 'ghost'", "You feel a chill as you approach. 'Leave your offering and be gone. \n'", "flower", bomb, false));
        leg.addTrader(new Trader("riddler", "a mysterious figure shrouded in shadows, the 'riddler' as a question for you", "I can be cracked, made and told. What am I? \n", "scroll", satchel, false));
        head.addTrader(new Trader("wyrm", "the fearsome 'wyrm' is looming angrily", "You dare approach my head, mortal? Nothing short of obliteration could ever slay me, you shall all perish. \n", "bomb", trophy, true));
        
    }
    

    // main game loop, keeps the game running until the player chooses to quit
    public void play() {
        
        printWelcome(); // print the welcome message to the player

        boolean finished = false; // this will keep track of whether the game is over
        while (!finished) {
            Command command = parser.getCommand(); // get the player's command input
            finished = processCommand(command); // process the command and check if the game is finished
        }
        System.out.println("");
        System.out.println("Thank you for playing. Goodbye!"); // print goodbye message when the game ends
    }

    // print the welcome message to the player
    private void printWelcome() {
        System.out.println();
        System.out.println("Welcome to Wyrmageddon!");
        System.out.println("Type 'help' if you need help.");
        System.out.println("You automatically can carry 10 weight! \n");
        System.out.println(currentRoom.getLongDescription()); // print the description of the current room
    }

    // process the player's command input
    private boolean processCommand(Command command) {
        boolean wantToQuit = false;

        // if the command is unknown, let the player know
        if (command.isUnknown()) {
            System.out.println("");
            System.out.println("I don't know what you mean...");
            return false;
        }

        String commandWord = command.getCommandWord();
        // check the command and call the appropriate method to handle it
        if (commandWord.equals("help")) {
            printHelp();
        } else if (commandWord.equals("go")) {
            goRoom(command); // move the player to a different room
        } else if (commandWord.equals("pick")) {
            pickItem(command); // pick up an item from the room
        } else if (commandWord.equals("drop")) {
            dropItem(command); // drop an item from the inventory
        } else if (commandWord.equals("back")) {
            backRoom(); //goes back to the last room visited
        } else if (commandWord.equals("inspect")) {
            inspectItem(command); // inspect an item in the player's inventory
        }else if (commandWord.equals("interact")) {
            interactTrader(command); //interact with a trader in the room
        }else if (commandWord.equals("check")) {
        playerInventory.showInventory(); // calls the inventory's method to display its contents
        }else if (commandWord.equals("give")) {
            return giveItemToTrader(command);  // call the method to handle the give command
        }else if (commandWord.equals("quit")) {
            wantToQuit = quit(command); // check if the player wants to quit
        }

        return wantToQuit;
    }

    // player tries to pick up an item from the room
    private void pickItem(Command command) {
        // check if there is a second word (item name)
        if (!command.hasSecondWord()) {
            System.out.println("");
            System.out.println("Pick what? \n");
            return;
        }

        String itemName = command.getSecondWord();
        // try to remove the item rom the room
        Item item = currentRoom.removeItem(itemName);
        if (item == null) {
            System.out.println("");
            System.out.println("There is no such item here. \n");
        } else if (playerInventory.canAddItem(item)) {
            System.out.println("");
            System.out.println("You picked up: " + item.getName());
            playerInventory.addItem(item); // add item to player's inventory
        } else {
            currentRoom.addItem(item); // put the item back if the player can't carry it
            System.out.println("");
            System.out.println("You can't carry that much weight. \n");
        }
    }

    // player drops an item into the room
    private void dropItem(Command command) {
        // check if there is a second word (item name)
        if (!command.hasSecondWord()) {
            System.out.println("");
            System.out.println("Drop what?");
            return;
        }

        String itemName = command.getSecondWord();
        // try to get the item from the player's inventory
        Item item = playerInventory.hasItem(itemName);
        if (item == null) {
            System.out.println("");
            System.out.println("You don't have that item.");
        } else {
            currentRoom.addItem(item); // put the item back in the room
            playerInventory.removeItem(item); // remove it from the player's inventory
            System.out.println("");
            System.out.println("You dropped: " + item.getName());
        }
    }
    
    
    // player inspects an item in their inventory
    private void inspectItem(Command command) {
        // check if there is a second word (item name)
        if (!command.hasSecondWord()) {
            System.out.println("");
            System.out.println("Inspect what?");
            return;
        }

        String itemName = command.getSecondWord();
        // try to get the item from the player's inventory
        Item item = playerInventory.hasItem(itemName);
        if (item == null) {
            System.out.println("");
            System.out.println("You don't have that item. \n");
        } else {
            System.out.println("");
            System.out.println(item.getDescription() + " It has a weight of " + item.getWeight()); // show item description
        }
    }

    // show available commands to the player
    private void printHelp() {
        System.out.println("");
        System.out.println("Your command words are:");
        parser.showCommands(); // this will list all the commands available
        System.out.println("");
    }

    // method to check if the player can enter a room (only the head requires rope)
    public boolean canEnter(Room nextRoom, Inventory inventory) {
        // check if the player is trying to enter the 'Head' room
        if (nextRoom.getName().equals("head")) {
            return inventory.checkItem("rope");  // check if the player has the rope to enter the head
        }
        return true; // all other areas can be entered freely
    }

    // method to check if the player can leave a room (only the head requires rope)
    public boolean canLeave(Inventory inventory) {
        // check if the player is trying to leave the 'Head' room
        if (currentRoom.getName().equals("head")) {
            return inventory.checkItem("rope");  // check if the player has the rope to leave the head
        }
        return true; // all other areas can be entered freely
    }

    // method that processes the player's movement to another room
    private void goRoom(Command command) {
        if (!command.hasSecondWord()) {
            System.out.println("Go where?");
            return;
        }

        String direction = command.getSecondWord();
        Room nextRoom = currentRoom.getExit(direction);

        if (nextRoom == null) {
            System.out.println("");
            System.out.println("There is no path! \n");
        } else {
            // check if the player is trying to enter the 'Head' room
            if (nextRoom.getName().equals("head") && !canEnter(nextRoom, playerInventory)) {
                System.out.println("");
                System.out.println("You can't enter the Head without a rope. \n");
            } else if (currentRoom.getName().equals("head") && !canLeave(playerInventory)) {
                // check if the player is trying to leave the 'Head' room
                System.out.println("");
                System.out.println("You can't leave the Head without a rope. \n");
            } else {
                roomHistory.push(currentRoom); // push the current room onto the back stack before moving
                currentRoom = nextRoom;  // move the player to the next room
                System.out.println("");
                System.out.println(currentRoom.getLongDescription()); // print the description of the new room
            }
        }
    }
    
    //goes back to last visited room (if last visited room exists)
    private void backRoom() {
    // check if there are any rooms in the history to go back to
        if (roomHistory.isEmpty()) {
            // if the stack is empty, let the player know they can't go back
            System.out.println("You haven't been anywhere to go back to. \n");
        } else {
            // take the last room from the stack and make it the current room
            currentRoom = roomHistory.pop(); // pop the last room from the stack
            // let the player know they moved back
            System.out.println("You go back to the previous room. \n");
            // show the description of the room they are now in
            System.out.println(currentRoom.getLongDescription());
        }
    }

    // method to quit the game
    private boolean quit(Command command) {
        if (command.hasSecondWord()) {
            System.out.println("");
            System.out.println("Quit what?"); //quit only activates if just quit
            return false;
        } else {
            return true; // end of game
        }
    }
    
     // interact with a trader by name
    private void interactTrader(Command command) {
        if (!command.hasSecondWord()) {
            System.out.println("Interact with whom? \n");
            return;
        }

        String traderName = command.getSecondWord();
        Trader trader = currentRoom.getTrader(traderName); // get the trader in the current room

        if (trader == null) {
            System.out.println("There is no one by that name here. \n"); //if trader does not exist, state it
        } else {
            System.out.println(trader.getDialogue()); // show trader's dialogue
        }
    }
    
    // method to start to give an item to a trader
    private boolean giveItemToTrader(Command command) {
        if (!command.hasSecondWord() || !command.hasThirdWord()) {
            System.out.println("Give what to whom? \n");
            return false;
        }

        String traderName = command.getSecondWord();
        String itemName = command.getThirdWord();

        // get the trader from the current room
        Trader trader = currentRoom.getTrader(traderName);
        if (trader == null) {
            System.out.println("There is no such trader here. \n");
            return false;
        }

        // get the item from the player's inventory
        Item itemToGive = playerInventory.hasItem(itemName);
        if (itemToGive == null) {
            System.out.println("You don't have a " + itemName + " to give. \n");
            return false;
        }

        // check if the game ended before statement of transaction (e.g., if the dragon is involved)
        if ((trader.isGameEnding()) && (command.getThirdWord().equals("bomb"))) {
 
            System.out.println("");
            System.out.println("KABOOM!! You blew up the treacherous Wyrm in an act of self-sacrifice, saving everyone! You Win!");
            gameEnded = true; // end the game if the dragon is given the bomb
            return true;
        }
        
        // attempt the trade with the trader using interactWithItem method
        String result = trader.interactWithItem(playerInventory, itemName, itemToGive);
        System.out.println(result);
        return false;
    }
    
}




  
