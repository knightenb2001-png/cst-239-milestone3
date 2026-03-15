package store;

/**
 * Armor product type
 */
public class Armor extends SalableProduct {

    private int defense;

    public Armor(String name, String description, double price, int quantity) {
        super(name, description, price, quantity);
       
    }

    public int getDefense() {
        return defense;
    }
}