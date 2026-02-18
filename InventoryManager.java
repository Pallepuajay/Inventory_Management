
import java.util.*;

public class InventoryManager {
    private Map<Integer, Product> products = new HashMap<>();

    public void addProduct(Product p) {
        products.put(p.getProductId(), p);
        System.out.println("Product added!");
    }

    public void showProducts() {
        for (Product p : products.values()) {
            p.display();
        }
    }

    public Product getProduct(int id) {
        if (!products.containsKey(id))
            throw new RuntimeException("Invalid Product ID");
        return products.get(id);
    }

    public void showLowStock() {
        for (Product p : products.values()) {
            if (p.getQuantity() < 5)
                p.display();
        }
    }
}
