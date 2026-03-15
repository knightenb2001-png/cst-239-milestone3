package store;

/**
 * Weapon product type
 */
public class Weapon extends SalableProduct {

    private int damage;

    public Weapon(String name, String description, double price, int quantity) {
        super(name, description, price, quantity);
        
    }

    public int getDamage() {
        return damage;
    }
}