import java.util.Scanner;
import src.model.Product;
import src.model.Cart;
import src.service.ProductService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductService productService = new ProductService();
        Cart cart = new Cart();

        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    adminMenu(sc, productService);
                    break;
                case 2:
                    userMenu(sc, productService, cart);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ---------------- ADMIN ----------------
    private static void adminMenu(Scanner sc, ProductService productService) {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Stock");
            System.out.println("4. Apply Discount");
            System.out.println("0. Back");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Stock: ");
                    int stock = sc.nextInt();

                    System.out.print("Discount (0–1): ");
                    double discount = sc.nextDouble();

                    productService.addProduct(
                            new Product(name, price, stock, discount));
                    System.out.println("Product added");
                    break;

                case 2:
                    productService.displayAllProducts();
                    break;

                case 3:
                    System.out.print("Product ID: ");
                    int pid = sc.nextInt();

                    System.out.print("New Stock: ");
                    int newStock = sc.nextInt();

                    System.out.println(
                            productService.updateStock(pid, newStock)
                                    ? "Stock updated"
                                    : "Update failed");
                    break;

                case 4:
                    System.out.print("Product ID: ");
                    int did = sc.nextInt();

                    System.out.print("Discount (0–1): ");
                    double d = sc.nextDouble();

                    System.out.println(
                            productService.updateDiscount(did, d)
                                    ? "Discount applied"
                                    : "Failed");
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ---------------- USER ----------------
    private static void userMenu(
            Scanner sc,
            ProductService productService,
            Cart cart) {
        while (true) {
            System.out.println("\n--- USER MENU ---");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. Update Cart Quantity");
            System.out.println("4. Remove from Cart");
            System.out.println("5. View Cart");
            System.out.println("6. Checkout");
            System.out.println("0. Back");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    productService.displayAllProducts();
                    break;

                case 2:
                    System.out.print("Product ID: ");
                    int pid = sc.nextInt();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    Product p = productService.getProductById(pid);
                    System.out.println(
                            (p != null && cart.addCartItem(p, qty))
                                    ? "Added to cart"
                                    : "Failed to add");
                    break;

                case 3:
                    System.out.print("Product ID: ");
                    int uid = sc.nextInt();

                    System.out.print("New Quantity: ");
                    int nq = sc.nextInt();

                    System.out.println(
                            cart.updateQuantity(uid, nq)
                                    ? "Updated"
                                    : "Update failed");
                    break;

                case 4:
                    System.out.print("Product ID: ");
                    int rid = sc.nextInt();

                    System.out.println(
                            cart.removeCartItem(rid)
                                    ? "Removed"
                                    : "Not found");
                    break;

                case 5:
                    cart.displayCart();
                    break;

                case 6:
                    cart.displayCart();
                    System.out.println("Total: " + cart.getTotalPrice());
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
