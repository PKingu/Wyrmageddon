
/**
 * This class is part of the "Wyrmageddon" application. 
 * "Wyrmageddon" is a very simple, text based adventure game. 
 * 
 * The Inventory staches all of the items that the player character has collected, and handles all of the weight decisions and dropping 
 * inventory items as well.
 * 
 */

import java.util.ArrayList;

public class Inventory {
    private ArrayList<Item> items;  // this will hold all the items the player is carrying
    private int maxWeight;          // the max weight the player can carry, like a backpack limit
    private int currentWeight;      // the current weight of everything the player is carrying

    // constructor to initialize the inventory with a max weight
    public Inventory(int maxWeight) {
        this.items = new ArrayList<>();
        this.maxWeight = maxWeight;
        this.currentWeight = 0;
    }

    // this method adds an item to the inventory, if the items dont exceed weight limit and aren't unpickable
    public void addItem(Item item) {
        if ((currentWeight + item.getWeight() <= maxWeight) && (item.getPickable() == true)){
            items.add(item);
            currentWeight += item.getWeight(); // add the weight of the item to the total
            System.out.println(item.getDescription() + "added to inventory. \n");
        } else {
            System.out.println("Can't carry that much weight! \n");
        }
    }

    // removes an item from the inventory
    public void removeItem(Item item) {
        if (items.remove(item)) {
            currentWeight -= item.getWeight();  // subtract the weight of the item being removed
            System.out.println(item.getDescription() + " removed from inventory. \n");
        } else {
            System.out.println("This item isn't in your inventory! \n");
        }
    }

    // this checks if the inventory is full (i.e., if the player can't carry any more weight)
    public boolean isFull() {
        return currentWeight >= maxWeight;
    }

    // this just lists all the items currently in the player's inventory
    public void showInventory() {
        if (items.isEmpty()) {
            System.out.println("Your inventory is empty. Maybe pick something up? \n");
        } else {
            System.out.println("Your inventory:");
            for (Item item : items) {
                System.out.println(item.getName() + "- " + item.getDescription()); // show each item in the inventory
            }
        }
        
    }
    
    // this method allows me to change the max weight the player can carry when picking up an item (e.g. magic satchel)
    public void setMaxWeight(int newMaxWeight) {
        this.maxWeight = newMaxWeight;
            
        }
    
    //this method checks if an item being added exceeds the weight limit or not 
    public boolean canAddItem(Item item) {
    return ((currentWeight + item.getWeight() <= maxWeight) && (item.getPickable() == true));  // checks if adding item exceeds max weight and is pickable
         }
         
    // checks if the inventory contains an item by its specefic name, returns as item
        public Item hasItem(String itemName) {
            for (Item item : items) {
                if (item.getName().equals(itemName)) {
                    return item;  // item found in inventory
                }
            }
            return null;  // item not found
    }
    
          // checks if the inventory contains an item by its specific item object
    public boolean checkItem_byItem(Item itemToCheck) {
        for (Item item : items) {
            if (item.equals(itemToCheck)) { // compares the actual Item objects
                return true; // item found in inventory
            }
        }
        return false; // item not found
    }
        
    
    // checks if the inventory contains an item by its specefic name, returns as boolean
        public boolean checkItem(String itemName) {
            for (Item item : items) {
                if (item.getName().equals(itemName)) {
                    return true;  // item found in inventory
                }
            }
            return false;  // item not found
    }
   
}
