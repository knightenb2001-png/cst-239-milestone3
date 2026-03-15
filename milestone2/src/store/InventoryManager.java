
package store;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages inventory in the store.
 */
public class InventoryManager {

    private ArrayList<SalableProduct> inventory;

 // Constructor
    public InventoryManager() {
        inventory = new ArrayList<>();
    }

    // Initialize inventory
    public void initializeInventory(ArrayList<SalableProduct> products) {
        inventory.addAll(products);
    }

    // Remove product when purchased
    public void removeProduct(SalableProduct product) {
        inventory.remove(product);
    }

    // Add product when purchase cancelled
    public void addProduct(SalableProduct product) {
        inventory.add(product);
    }

    // Return full inventory
    public ArrayList<SalableProduct> getInventory() {
        return inventory;
    }

    // Display inventory
    public void displayInventory() {
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println(i + ": " + inventory.get(i));
        }
    }

    }