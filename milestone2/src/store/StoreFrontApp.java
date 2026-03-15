package store;

import java.util.ArrayList;
import java.util.Scanner;

public class StoreFrontApp {

    public static void main(String[] args) {

        InventoryManager inventoryManager = new InventoryManager();
        ShoppingCart cart = new ShoppingCart();

        // Initialize products
        ArrayList<SalableProduct> products = new ArrayList<>();

        products.add(new Weapon("Sword", "Sharp blade", 50, 10));
        products.add(new Weapon("Bow", "Long range weapon", 40, 5));
        products.add(new Armor("Shield", "Protective shield", 35, 8));
        products.add(new Armor("Helmet", "Head protection", 25, 6));
        products.add(new Health("Potion", "Restore health", 15, 20));

        inventoryManager.initializeInventory(products);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Adventure Store!");

        while (running) {

            System.out.println("\n1. View Inventory");
            System.out.println("2. Buy Product");
            System.out.println("3. View Cart");
            System.out.println("4. Cancel Purchase");
            System.out.println("5. Checkout");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    inventoryManager.displayInventory();
                    break;

                case 2:
                    inventoryManager.displayInventory();
                    System.out.println("Select product number:");
                    int buyChoice = scanner.nextInt();

                    SalableProduct product = inventoryManager.getInventory().get(buyChoice);

                    inventoryManager.removeProduct(product);
                    cart.addToCart(product);

                    System.out.println("Item added to cart.");
                    break;

                case 3:
                    cart.displayCart();
                    break;

                case 4:
                    cart.displayCart();
                    System.out.println("Select item number to cancel:");
                    int cancelChoice = scanner.nextInt();

                    SalableProduct cancelProduct = cart.getCartItems().get(cancelChoice);

                    cart.removeFromCart(cancelProduct);
                    inventoryManager.addProduct(cancelProduct);

                    System.out.println("Item returned to inventory.");
                    break;

                case 5:
                    cart.clearCart();
                    System.out.println("Checkout complete.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}
