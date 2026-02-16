package src.model;

import java.util.ArrayList;

public class Cart {

    // instance variables
    private ArrayList<CartItem> items;

    // constructor
    public Cart() {
        this.items = new ArrayList<CartItem>();
    }

    // getter
    public CartItem getCartItem(int productId) {
        for (CartItem cartitem : this.items) {
            if (cartitem.getProduct().getId() == productId) {
                return cartitem;
            }
        }
        return null;
    }

    public int getCartItemCount() {
        return this.items.size();
    }

    // helper methods
    public boolean addCartItem(Product product, int quantity) {
        if (product == null || quantity <= 0) {
            return false;
        }
        if (quantity > product.getStock()) {
            return false;
        }
        for (CartItem cartItem : this.items) {
            if (cartItem.getProduct().getId() == product.getId()) {
                int newQty = cartItem.getQuantity() + quantity;
                if (newQty > product.getStock()) {
                    return false;
                }
                cartItem.setQuantity(newQty);
                return true;
            }
        }
        this.items.add(new CartItem(product, quantity));
        return true;
    }

    public boolean removeCartItem(int productId) {
        for (CartItem cartItem : this.items) {
            if (cartItem.getProduct().getId() == productId) {
                this.items.remove(cartItem);
                return true;
            }
        }
        return false;
    }

    public boolean updateQuantity(int productId, int newQuantity) {
        for (CartItem cartitem : this.items) {
            if (cartitem.getProduct().getId() == productId) {
                if (newQuantity <= 0 || newQuantity > cartitem.getProduct().getStock()) {
                    return false;
                }
                cartitem.setQuantity(newQuantity);
                return true;
            }
        }
        return false;
    }

    public void displayCart() {
        if (items.size() == 0) {
            System.out.println("Cart is empty");
            return;
        }
        for (CartItem cartitem : items) {
            System.out.println(cartitem.toString());
        }
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem cartitem : items) {
            total += cartitem.getSubTotal();
        }
        return total;
    }

}
