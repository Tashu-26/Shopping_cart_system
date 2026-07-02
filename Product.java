import java.io.Serializable;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String productId;
    private String productName;
    private double price;
    private int quantity;

    public Product() {}

    public Product(String productId, String productName, double price, int quantity) {
        setProductId(productId);
        setProductName(productName);
        setPrice(price);
        setQuantity(quantity);
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) {
        if (productId == null || productId.isBlank()) throw new IllegalArgumentException("Product ID cannot be blank");
        this.productId = productId.trim();
    }

    // convenience id methods used by services/UI
    public String getId() { return getProductId(); }
    public void setId(String id) { setProductId(id); }

    public String getProductName() { return productName; }
    public void setProductName(String productName) {
        if (productName == null || productName.isBlank()) throw new IllegalArgumentException("Product name cannot be blank");
        this.productName = productName.trim();
    }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return productId + " - " + productName + " (₹" + price + ", qty:" + quantity + ")";
    }
}
