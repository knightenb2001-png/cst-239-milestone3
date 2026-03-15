package store;

/**
 * Base class representing a product that can be sold in the store.
 */
public class SalableProduct implements Comparable<SalableProduct> {

    protected String name;
    protected String description;
    protected double price;
    protected int quantity;

    /**
     * Constructor for SalableProduct
     */
    public SalableProduct(String name, String description, double price, int quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    /**
     * Purchase product
     */
    public void purchase(int qty) {
        if (qty <= quantity) {
            quantity -= qty;
        }
    }

    /**
     * Cancel purchase and return product
     */
    public void cancel(int qty) {
        quantity += qty;
    }

    public void display() {
        System.out.println(name + " | $" + price + " | Qty: " + quantity); 
    }
   
        @Override
        public int compareTo(SalableProduct other) {

            int nameCompare = this.getName().compareToIgnoreCase(other.getName());

            if (nameCompare != 0) {
                return nameCompare;
            }

            return Double.compare(this.getPrice(), other.getPrice());
        }
            @Override
            public String toString() {
                return name + " | $" + price + " | Qty: " + quantity;
            }
 
         
        }