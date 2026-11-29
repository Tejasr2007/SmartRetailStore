
package service;

import java.util.LinkedList;
import model.Product;
import model.CartItem;

public class ShoppingCart {

    private LinkedList<CartItem> cart = new LinkedList<>();

    // Add product to cart
    public void addToCart(Product product, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (quantity > product.getStockQuantity()) {
            System.out.println("Insufficient stock!");
            return;
        }

        for (CartItem item : cart) {

            if (item.getProduct().getProductId() == product.getProductId()) {

                int newQuantity = item.getQuantity() + quantity;

                if (newQuantity > product.getStockQuantity()) {
                    System.out.println("Insufficient stock!");
                    return;
                }

                item.setQuantity(newQuantity);
                System.out.println("Cart quantity updated!");
                return;
            }
        }

        cart.add(new CartItem(product, quantity));

        System.out.println("Product added to cart!");
    }

    // View cart
    public void viewCart() {

        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        System.out.println("----- SHOPPING CART -----");

        for (CartItem item : cart) {

            System.out.println("Product: " +
                    item.getProduct().getProductName());

            System.out.println("Quantity: " + item.getQuantity());

            System.out.println("Subtotal: Rs." +
                    item.getSubtotal());

            System.out.println("--------------------");
        }
    }

    // Calculate total
    public double calculateTotal() {

        double total = 0;

        for (CartItem item : cart) {
            total += item.getSubtotal();
        }

        return total;
    }

    // Remove product
    public void removeFromCart(int productId) {

        boolean removed = cart.removeIf(
            item -> item.getProduct().getProductId() == productId
        );

        if (removed) {
            System.out.println("Product removed from cart!");
        } else {
            System.out.println("Product not found in cart!");
        }
    }

    // Clear cart
    public void clearCart() {
        cart.clear();
        System.out.println("Cart cleared!");
    }

    // Get cart items
    public LinkedList<CartItem> getCartItems() {
        return cart;
    }
}
