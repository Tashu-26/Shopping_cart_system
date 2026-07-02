import java.io.Serializable;

public class Order implements Serializable {
    private static final long serialVersionUID = 1L;

    private String orderId;
    private String customerId;
    private String productId;
    private int quantity;
    private double totalPrice;

    public Order() {}

    public Order(String orderId, String customerId, String productId, int quantity, double totalPrice) {
        setOrderId(orderId);
        setCustomerId(customerId);
        setProductId(productId);
        setQuantity(quantity);
        setTotalPrice(totalPrice);
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) {
        if (orderId == null || orderId.isBlank()) throw new IllegalArgumentException("Order ID cannot be blank");
        this.orderId = orderId.trim();
    }

    public String getId() { return getOrderId(); }
    public void setId(String id) { setOrderId(id); }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) {
        if (customerId == null || customerId.isBlank()) throw new IllegalArgumentException("Customer ID cannot be blank");
        this.customerId = customerId.trim();
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) {
        if (productId == null || productId.isBlank()) throw new IllegalArgumentException("Product ID cannot be blank");
        this.productId = productId.trim();
    }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        this.quantity = quantity;
    }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) {
        if (totalPrice < 0) throw new IllegalArgumentException("Total price cannot be negative");
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return orderId + " | C:" + customerId + " | P:" + productId + " | qty:" + quantity + " | ₹" + totalPrice;
    }
}
