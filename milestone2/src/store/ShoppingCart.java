package store;

import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<SalableProduct> cart;

    public ShoppingCart() {
        cart = new ArrayList<>();
    }

    // Add item when purchased
    public void addToCart(SalableProduct product) {
        cart.add(product);
    }

    // Remove item if cancelled
    public void removeFromCart(SalableProduct product) {
        cart.remove(product);
    }

    // View cart
    public ArrayList<SalableProduct> getCartItems() {
        return cart;
    }

    // Empty cart
    public void clearCart() {
        cart.clear();
    }

    // Display cart
    public void displayCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            for (int i = 0; i < cart.size(); i++) {
                System.out.println(i + ": " + cart.get(i));
            }
        }
    }
}
