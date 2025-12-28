
/**
 
 *This class is part of the "Wyrmageddon" application. 
 * "Wyrmageddon" is a very simple, text based adventure game.  
 * 
 * 
 * The trader class is for NPCs which will offer you a good or some form of reward for an exchange of items.
 * 
 * 
 */

public class Trader {
    private String name; // name of the trader
    private String description; // description of the trader
    private String dialogue; // what the trader says when interacted with
    private String itemNeeded; // item that the trader needs
    private Item itemGiven; // item that the trader gives in return
    private boolean endsGame; // if true, giving the item ends the game (for dragon)

    public Trader(String name, String description, String dialogue, String itemNeeded, Item itemGiven, boolean endsGame) {
        this.name = name;
        this.description = description;
        this.dialogue = dialogue;
        this.itemNeeded = itemNeeded;
        this.itemGiven = itemGiven;
        this.endsGame = endsGame;
    }

    // get the trader's name
    public String getName() {
        return name;
    }

    // get the trader's description
    public String getDescription() {
        return description;
    }
    
    // method to interact with a specific item with a trader
    public String interactWithItem(Inventory inventory, String itemName, Item itemToGive) {
    if (itemName.equals(itemNeeded) && inventory.checkItem_byItem(itemToGive)) {
        // item is valid, proceed with the trade, if names match
        inventory.removeItem(itemToGive); // remove the item from inventory
        inventory.addItem(itemGiven); // add the new item to inventory
        if (itemGiven.getName().equals("satchel")) {
            // if the item is a Satchel, increase the max weight
            inventory.setMaxWeight(15); // increases the max weight to 15
            System.out.println("Your max carry weight has increased to 15 weight.\n");
        }
        return "You gave " + itemToGive.getName() + " to " + name + " and received " + itemGiven.getName() + "\n";
    } else if (endsGame && itemName == "bomb") {
        return "KABOOM!! You blew up the treacherous Wyrm in an act of self-sacrifice, saving everyone! You Win!";
    } else {
        return name + " does not need that item right now. \n";
    }
}

// interact with the trader (return their dialogue)
    public String getDialogue() {
        return dialogue;
    }
    
// checks if interacting with this trader ends the game
    public boolean isGameEnding() {
        return endsGame; // just returns the endsGame flag
    }
    
}

