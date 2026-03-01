package app;

import java.util.ArrayList;

public class InventoryManager {

    private ArrayList<SalableProduct> products;

    public InventoryManager() {
        products = new ArrayList<>();
    }

    public void addProduct(SalableProduct product) {
        products.add(product);
    }

    public SalableProduct getProduct(String name) {
        for (SalableProduct p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    public void displayProducts() {
        for (SalableProduct p : products) {
            System.out.println(p);
        }
    }
}
