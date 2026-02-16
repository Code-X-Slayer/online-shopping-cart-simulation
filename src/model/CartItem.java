package src.model;

// CartItem class
public class CartItem {

    // instance variables
    private Product product;
    private int quantity;

    // constructor
    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        this.product = product;
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        this.quantity = quantity;
    }

    // getters
    public Product getProduct() {
        return this.product;
    }

    public int getQuantity() {
        return this.quantity;
    }

    // setters
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        this.quantity = quantity;
    }

    // helper methods
    public double getSubTotal() {
        return this.product.getDiscountedPrice() * this.quantity;
    }

    public String toString() {
        return String.format("CartItem [product=%s, quantity=%d, price=%.2f]", product, quantity, getSubTotal());
    }
}
