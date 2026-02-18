
public class Order {
    private int orderId;
    private int productId;
    private int quantity;
    private int totalAmount;

    public Order(int orderId, Product product, int quantity, double discountPercent)
            throws InsufficientStockException {

        product.reduceQuantity(quantity);

        this.orderId = orderId;
        this.productId = product.getProductId();
        this.quantity = quantity;

        double amount = product.getPrice() * quantity;
        double discount = amount * (discountPercent / 100);
        double finalAmount = amount - discount;

        this.totalAmount = (int) finalAmount; // Explicit casting
    }

    public void display() {
        System.out.println("OrderID: " + orderId +
                " ProductID: " + productId +
                " Qty: " + quantity +
                " Total: " + totalAmount);
    }
}
