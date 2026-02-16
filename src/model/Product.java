package src.model;

// Product class
public class Product {

    // static variable
    static int count = 0;

    // instance variables
    private int id;
    private String name;
    private double price;
    private int stock;
    private double discount;

    // constructor
    public Product(String name, double price, int stock, double discount) {
        this.id = ++count;
        this.name = name;
        if (price > 0) {
            this.price = price;
        } else {
            this.price = 0;
        }
        if (stock > 0) {
            this.stock = stock;
        } else {
            this.stock = 0;
        }
        if (discount >= 0 && discount <= 1) {
            this.discount = discount;
        } else {
            this.discount = 0;
        }
    }

    // getters
    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public int getStock() {
        return this.stock;
    }

    public double getDiscount() {
        return this.discount;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    public void setDiscount(double discount) {
        if (discount >= 0 && discount <= 1) {
            this.discount = discount;
        }
    }

    // helper methods
    public double getDiscountedPrice() {
        return this.price * (1 - this.discount);
    }

    public String toString() {
        return String.format("Product [id=%d, name=%s, price=%.2f, stock=%d, discount=%.2f]", id, name, price, stock,
                discount);
    }

}
