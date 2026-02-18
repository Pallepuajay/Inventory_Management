
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthManager auth = new AuthManager();
        InventoryManager manager = new InventoryManager();
        int orderCounter = 1;

        while (true) {
            System.out.println("\n1. Signup\n2. Login\n3. Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Username Password Role(ADMIN/CUSTOMER): ");
                auth.signup(sc.next(), sc.next(), sc.next());
            }
            else if (ch == 2) {
                System.out.print("Username Password: ");
                User user = auth.login(sc.next(), sc.next());

                while (true) {
                    System.out.println("\n1.Add Product 2.View Products 3.Place Order 4.Low Stock 5.Logout");
                    int choice = sc.nextInt();

                    try {
                        if (choice == 1 && user.getRole().equals("ADMIN")) {
                            System.out.print("ID Name Price Qty: ");
                            manager.addProduct(new Product(
                                    sc.nextInt(), sc.next(), sc.nextDouble(), sc.nextInt()));
                        }
                        else if (choice == 2) {
                            manager.showProducts();
                        }
                        else if (choice == 3) {
                            System.out.print("ProductID Qty Discount%: ");
                            int pid = sc.nextInt();
                            int qty = sc.nextInt();
                            double discount = sc.nextDouble();
                            Order order = new Order(orderCounter++,
                                    manager.getProduct(pid), qty, discount);
                            order.display();
                        }
                        else if (choice == 4) {
                            manager.showLowStock();
                        }
                        else if (choice == 5) {
                            break;
                        }
                        else {
                            System.out.println("Invalid or Unauthorized action!");
                        }
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            }
            else {
                System.out.println("Exiting...");
                break;
            }
        }
    }
}
