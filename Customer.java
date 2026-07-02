import java.io.Serializable;

public class Customer implements Serializable 
{
    private static final long serialVersionUID = 1L;

    private String customerId;
    private String customerName;
    private String email;

    public Customer() {}

    public Customer(String customerId, String customerName, String email) 
    {
        setCustomerId(customerId);
        setCustomerName(customerName);
        setEmail(email);
    }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId)
    {
        if (customerId == null || customerId.isBlank()) throw new IllegalArgumentException("Customer ID cannot be blank");
        this.customerId = customerId.trim();
    }

    public String getId() { return getCustomerId(); }
    public void setId(String id) { setCustomerId(id); }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) 
    {
        if (customerName == null || customerName.isBlank()) throw new IllegalArgumentException("Customer name cannot be blank");
        this.customerName = customerName.trim();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) 
    {
        if (email == null) email = "";
        this.email = email.trim();
    }

    @Override
    public String toString() 
    {
        return customerId + " - " + customerName + " (" + email + ")";
    }
}
