package store;

import java.util.Scanner;

/**
 * Main Store Front console application
 */
public class StoreFrontApp {

    public static void main(String[] args) {

        InventoryManager inventory = new InventoryManager();

        // Hard coded inventory
        inventory.addProduct(new Weapon("Sword", "Steel sword", 100, 10, 25));
        inventory.addProduct(new Weapon("Bow", "Long range bow", 120, 5, 20));

        inventory.addProduct(new Armor("Helmet", "Iron helmet", 80, 8, 15));
        inventory.addProduct(new Armor("Chestplate", "Heavy armor", 150, 6, 30));

        inventory.addProduct(new Health("Potion", "Health potion", 25, 20, 50));

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to the Adventure Store ===");

        boolean running = true;

        while (running) {

            System.out.println("\n1. View Inventory");
            System.out.println("2. Purchase Product");
            System.out.println("3. Cancel Purchase");
            System.out.println("4. Exit");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    inventory.displayProducts();
                    break;

                case 2:
                    inventory.displayProducts();
                    System.out.println("Enter product number:");
                    int buyIndex = scanner.nextInt() - 1;

                    System.out.println("Enter quantity:");
                    int buyQty = scanner.nextInt();

                    inventory.purchaseProduct(buyIndex, buyQty);
                    System.out.println("Purchase successful!");
                    break;

                case 3:
                    inventory.displayProducts();
                    System.out.println("Enter product number:");
                    int cancelIndex = scanner.nextInt() - 1;

                    System.out.println("Enter quantity:");
                    int cancelQty = scanner.nextInt();

                    inventory.cancelPurchase(cancelIndex, cancelQty);
                    System.out.println("Purchase canceled.");
                    break;

                case 4:
                    running = false;
                    System.out.println("Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}