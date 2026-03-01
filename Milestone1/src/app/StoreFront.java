package app;

import java.util.Scanner;

public class StoreFront {

    public static void main(String[] args) {

        InventoryManager inventory = new InventoryManager();
        ShoppingCart cart = new ShoppingCart();
        Scanner scanner = new Scanner(System.in);

        inventory.addProduct(new SalableProduct("PS5", "PlayStation 5 Console", 499.99, 3));
        inventory.addProduct(new SalableProduct("Airpods", "Wireless Earbuds", 249.99, 15));

        System.out.println("Welcome to the Store!");
        inventory.displayProducts();

        System.out.println("Enter product name to purchase:");
        String choice = scanner.nextLine();

        SalableProduct selectedProduct = inventory.getProduct(choice);

        if (selectedProduct != null && selectedProduct.getQuantity() > 0) {
            cart.addToCart(selectedProduct);
            selectedProduct.reduceQuantity(1);
            System.out.println("Product added to cart.");
        } else {
            System.out.println("Product not available.");
        }

        cart.displayCart();

        System.out.println("Type 'checkout' to complete or 'cancel' to cancel purchase:");
        String action = scanner.nextLine();

        if (action.equalsIgnoreCase("checkout")) {
            cart.checkout();
        } else {
            cart.cancelPurchase();
        }

        scanner.close();
    }
}
