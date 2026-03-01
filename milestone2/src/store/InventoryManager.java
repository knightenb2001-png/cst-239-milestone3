package store;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages inventory in the store.
 */
public class InventoryManager {

    private List<SalableProduct> products = new ArrayList<>();

    public void addProduct(SalableProduct product) {
        products.add(product);
    }

    public void displayProducts() {

        System.out.println("\nAvailable Products:");

        for (int i = 0; i < products.size(); i++) {
            System.out.print((i + 1) + ". ");
            products.get(i).display();
        }
    }

    public void purchaseProduct(int index, int qty) {

        SalableProduct product = products.get(index);
        product.purchase(qty);
    }

    public void cancelPurchase(int index, int qty) {

        SalableProduct product = products.get(index);
        product.cancel(qty);
    }
}