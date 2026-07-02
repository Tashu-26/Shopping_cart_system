import java.util.List;

public class CustomerService {
    private final String FILE = "customers.ser";
    private List<Customer> customers;

    public CustomerService() {
        customers = FileUtil.loadList(FILE);
    }

    public List<Customer> getAllCustomers() { return customers; }

    public Customer getById(String id) {
        if (id == null) return null;
        for (Customer c : customers) if (c.getId().equals(id)) return c;
        return null;
    }

    public void addCustomer(Customer c) {
        if (getById(c.getId()) != null) throw new IllegalArgumentException("Customer ID already exists: " + c.getId());
        customers.add(c);
        save();
    }

    public void updateCustomer(Customer c) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(c.getId())) {
                customers.set(i, c);
                save();
                return;
            }
        }
        throw new IllegalArgumentException("Customer not found: " + c.getId());
    }

    public void deleteCustomer(String id) {
        customers.removeIf(c -> c.getId().equals(id));
        save();
    }

    private void save() { FileUtil.saveList(FILE, customers); }
}
