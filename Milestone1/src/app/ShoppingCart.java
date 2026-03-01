package app;

import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<SalableProduct> cartItems;

    public ShoppingCart() {
        cartItems = new ArrayList<>();
    }

    public void addToCart(SalableProduct product) {
        cartItems.add(product);
    }

    public void displayCart() {
        System.out.println("Items in Cart:");
        for (SalableProduct p : cartItems) {
            System.out.println(p);
        }
    }

    public void checkout() {
        System.out.println("Purchase completed.");
        cartItems.clear();
    }

    public void cancelPurchase() {
        System.out.println("Purchase canceled.");
        cartItems.clear();
    }
}
