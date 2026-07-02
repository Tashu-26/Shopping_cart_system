import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class OrderForm extends JFrame {
    private OrderService orderService;
    private ProductService productService;
    private CustomerService customerService;

    private JComboBox<String> cboCustomer, cboProduct;
    private JSpinner spQty;
    private JTextField txtOrderId;
    private DefaultTableModel model;

    public OrderForm(OrderService orderService, ProductService productService, CustomerService customerService) {
        this.orderService = orderService;
        this.productService = productService;
        this.customerService = customerService;

        setTitle("🛒 Orders");
        setSize(920, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout()); header.setBackground(new Color(241,196,15));
        JLabel title = new JLabel("Place / View Orders", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20)); title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER); add(header, BorderLayout.NORTH);

        // form left
        JPanel form = new JPanel(new GridBagLayout()); form.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        form.setBackground(new Color(255,249,219));
        GridBagConstraints c = new GridBagConstraints(); c.insets = new Insets(8,8,8,8); c.fill = GridBagConstraints.HORIZONTAL;

        txtOrderId = new JTextField(12);
        cboCustomer = new JComboBox<>();
        cboProduct = new JComboBox<>();
        spQty = new JSpinner(new SpinnerNumberModel(1,1,1000,1));

        reloadCombos();

        int y=0;
        c.gridx=0; c.gridy=y; form.add(new JLabel("Order ID:"), c);
        c.gridx=1; c.gridy=y++; form.add(txtOrderId, c);
        c.gridx=0; c.gridy=y; form.add(new JLabel("Customer:"), c);
        c.gridx=1; c.gridy=y++; form.add(cboCustomer, c);
        c.gridx=0; c.gridy=y; form.add(new JLabel("Product:"), c);
        c.gridx=1; c.gridy=y++; form.add(cboProduct, c);
        c.gridx=0; c.gridy=y; form.add(new JLabel("Quantity:"), c);
        c.gridx=1; c.gridy=y++; form.add(spQty, c);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0)); actions.setOpaque(false);
        JButton btnAdd = coloredButton("Place Order", new Color(46,204,113));
        JButton btnDelete = coloredButton("Delete Order", new Color(231,76,60));
        JButton btnClear = coloredButton("Clear", new Color(155,89,182));
        actions.add(btnAdd); actions.add(btnDelete); actions.add(btnClear);
        c.gridx=0; c.gridy=y; c.gridwidth=2; form.add(actions, c);

        add(form, BorderLayout.WEST);

        // table right
        model = new DefaultTableModel(new String[]{"OrderID","Customer","Product","Qty","Total"}, 0) {
            public boolean isCellEditable(int r,int c){ return false; }
        };
        JTable table = new JTable(model); refreshTable();
        JScrollPane sp = new JScrollPane(table); sp.setBorder(BorderFactory.createTitledBorder("Orders"));
        add(sp, BorderLayout.CENTER);

        // table click -> populate fields
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    txtOrderId.setText(model.getValueAt(r,0).toString());
                    selectComboById(cboCustomer, model.getValueAt(r,1).toString().split(" - ")[0]);
                    selectComboById(cboProduct, model.getValueAt(r,2).toString().split(" - ")[0]);
                    spQty.setValue(Integer.parseInt(model.getValueAt(r,3).toString()));
                }
            }
        });

        // actions
        btnAdd.addActionListener(a -> {
            try {
                String orderId = txtOrderId.getText().trim();
                if (orderId.isEmpty()) orderId = generateOrderId();
                String custSel = (String) cboCustomer.getSelectedItem();
                String prodSel = (String) cboProduct.getSelectedItem();
                if (custSel == null || prodSel == null) throw new IllegalArgumentException("Select customer and product");
                String customerId = parseId(custSel);
                String productId = parseId(prodSel);
                int qty = (Integer) spQty.getValue();

                // create order & add via service (which will update product stock)
                Order o = new Order(orderId, customerId, productId, qty, 0.0);
                orderService.addOrder(o, productService, customerService);
                refreshTable();
                reloadCombos(); // product stock changed
                JOptionPane.showMessageDialog(this, "Order placed", "Info", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
        });

        btnDelete.addActionListener(a -> {
            try {
                String id = txtOrderId.getText().trim();
                if (id.isEmpty()) throw new IllegalArgumentException("Enter Order ID to delete");
                orderService.deleteOrder(id);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Order deleted", "Info", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
        });

        btnClear.addActionListener(a -> clearFields());
    }

    private String generateOrderId() {
        return "O" + (orderService.getAllOrders().size() + 1);
    }

    private JButton coloredButton(String text, Color bg) {
        JButton b = new JButton(text); b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif", Font.BOLD, 13)); return b;
    }

    private void reloadCombos() {
        cboCustomer.removeAllItems();
        for (Customer c : customerService.getAllCustomers()) cboCustomer.addItem(c.getId() + " - " + c.getCustomerName());

        cboProduct.removeAllItems();
        for (Product p : productService.getAllProducts()) cboProduct.addItem(p.getId() + " - " + p.getProductName() + " (₹" + p.getPrice() + ", qty:" + p.getQuantity() + ")");
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Order o : orderService.getAllOrders()) {
            Customer c = customerService.getById(o.getCustomerId());
            Product p = productService.getById(o.getProductId());
            String cDisp = (c==null) ? o.getCustomerId() : (c.getId() + " - " + c.getCustomerName());
            String pDisp = (p==null) ? o.getProductId() : (p.getId() + " - " + p.getProductName());
            model.addRow(new Object[]{o.getId(), cDisp, pDisp, o.getQuantity(), o.getTotalPrice()});
        }
        reloadCombos();
    }

    private String parseId(String item) {
        if (item == null) return null;
        if (!item.contains(" - ")) return item.split(" ")[0];
        return item.substring(0, item.indexOf(" - ")).trim();
    }

    private void selectComboById(JComboBox<String> combo, String idToSelect) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);
            if (item.startsWith(idToSelect + " ")) { combo.setSelectedIndex(i); return; }
        }
    }

    private void clearFields() {
        txtOrderId.setText("");
        spQty.setValue(1);
        if (cboCustomer.getItemCount() > 0) cboCustomer.setSelectedIndex(0);
        if (cboProduct.getItemCount() > 0) cboProduct.setSelectedIndex(0);
    }
}
