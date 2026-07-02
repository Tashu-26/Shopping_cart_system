import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {
    private final ProductService productService = new ProductService();
    private final CustomerService customerService = new CustomerService();
    private final OrderService orderService = new OrderService();

    public MainMenu() {
        setTitle("🛒 Shopping Cart System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(58, 123, 213));
        JLabel title = new JLabel("Shopping Cart System", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        header.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        header.add(title, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // Buttons
        JPanel center = new JPanel(new GridLayout(5, 1, 12, 12));
        center.setBackground(new Color(245, 245, 245));
        center.setBorder(BorderFactory.createEmptyBorder(24, 60, 24, 60));

        JButton btnProducts = createButton("📦 Manage Products", new Color(72, 201, 176));
        JButton btnCustomers = createButton("👥 Manage Customers", new Color(241, 148, 138));
        JButton btnOrder = createButton("🛒 Place Order", new Color(241, 196, 15));
        JButton btnViewOrders = createButton("📄 View Orders", new Color(155, 89, 182));
        JButton btnExit = createButton("❌ Exit", new Color(133, 146, 158));

        center.add(btnProducts);
        center.add(btnCustomers);
        center.add(btnOrder);
        center.add(btnViewOrders);
        center.add(btnExit);

        add(center, BorderLayout.CENTER);

        // Actions: open forms passing same service instances
        btnProducts.addActionListener(e -> SwingUtilities.invokeLater(() -> new ProductForm(productService).setVisible(true)));
        btnCustomers.addActionListener(e -> SwingUtilities.invokeLater(() -> new CustomerForm(customerService).setVisible(true)));
        btnOrder.addActionListener(e -> SwingUtilities.invokeLater(() -> new OrderForm(orderService, productService, customerService).setVisible(true)));
        btnViewOrders.addActionListener(e -> SwingUtilities.invokeLater(() -> {
            // open OrderForm which contains table too (same form handles view)
            new OrderForm(orderService, productService, customerService).setVisible(true);
        }));
        btnExit.addActionListener(e -> System.exit(0));
    }

    private JButton createButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 16));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}
