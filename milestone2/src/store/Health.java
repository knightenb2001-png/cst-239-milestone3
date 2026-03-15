package store;

/**
 * Health product type
 */
public class Health extends SalableProduct {

    private int healAmount;

    public Health(String name, String description, double price, int quantity) {
        super(name, description, price, quantity);
        
    }

    public int getHealAmount() {
        return healAmount;
    }
}