package src.service;

import src.model.Product;
import java.util.ArrayList;

// ProductService class
public class ProductService {

    // instance variables
    private ArrayList<Product> products;

    // constructor
    public ProductService() {
        products = new ArrayList<Product>();
    }

    // getters
    public Product getProduct(int index) {
        if (index < 0 || index >= this.products.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        return this.products.get(index);
    }

    public int getProductCount() {
        return this.products.size();
    }

    // setters
    public void setProduct(int index, Product product) {
        if (index < 0 || index >= this.products.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        this.products.set(index, product);
    }

    // helper methods
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        products.add(product);
    }

    public boolean removeProduct(int productId) {
        Product product = getProductById(productId);
        if (product == null) {
            return false;
        }
        products.remove(product);
        return true;
    }

    public void displayAllProducts() {
        if (products.size() == 0) {
            System.out.println("No products available");
        } else {
            for (Product product : products) {
                System.out.println(product.toString());
            }
        }
    }

    public Product getProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public boolean updateStock(int productId, int newStock) {
        Product product = getProductById(productId);
        if (product == null || newStock < 0) {
            return false;
        }
        product.setStock(newStock);
        return true;
    }

    public boolean updateDiscount(int productId, double newDiscount) {
        Product product = getProductById(productId);
        if (product == null || newDiscount < 0 || newDiscount > 1) {
            return false;
        }
        product.setDiscount(newDiscount);
        return true;
    }
}
