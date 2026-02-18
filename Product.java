
public class Product {
    private int productId;
    private String name;
    private double price;
    private int quantity;

    public Product(int productId, String name, double price, int quantity) {
        if (price < 0 || quantity < 0)
            throw new IllegalArgumentException("Invalid price or quantity.");
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Invalid quantity.");
        this.quantity = quantity;
    }

    public void reduceQuantity(int qty) throws InsufficientStockException {
        if (qty > quantity)
            throw new InsufficientStockException("Insufficient stock!");
        quantity -= qty;
    }

    public void display() {
        System.out.println(productId + " | " + name + " | Price: " + price + " | Qty: " + quantity);
    }
}
