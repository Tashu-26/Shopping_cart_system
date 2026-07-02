import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductForm extends JFrame {
    private ProductService service;
    private JTextField txtId, txtName, txtPrice, txtQty;
    private DefaultTableModel model;

    public ProductForm(ProductService service) {
        this.service = service;
        setTitle(" Manage Products");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // header
        JPanel header = new JPanel();
        header.setBackground(new Color(72, 201, 176));
        JLabel lbl = new JLabel("Manage Products", SwingConstants.CENTER);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.add(lbl);
        add(header, BorderLayout.NORTH);

        // form left
        JPanel left = new JPanel(new GridLayout(5, 2, 8, 8));
        left.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        left.setBackground(new Color(236,253,245));

        txtId = new JTextField();
        txtName = new JTextField();
        txtPrice = new JTextField();
        txtQty = new JTextField();

        left.add(new JLabel("Product ID:")); left.add(txtId);
        left.add(new JLabel("Name:")); left.add(txtName);
        left.add(new JLabel("Price:")); left.add(txtPrice);
        left.add(new JLabel("Quantity:")); left.add(txtQty);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JButton btnAdd = coloredButton("Add", new Color(46,204,113));
        JButton btnUpdate = coloredButton("Update", new Color(52,152,219));
        JButton btnDelete = coloredButton("Delete", new Color(231,76,60));
        JButton btnClear = coloredButton("Clear", new Color(155,89,182));
        btnPanel.add(btnAdd); btnPanel.add(btnUpdate); btnPanel.add(btnDelete); btnPanel.add(btnClear);
        left.add(new JLabel()); left.add(btnPanel);

        add(left, BorderLayout.WEST);

        // table right
        model = new DefaultTableModel(new String[]{"ID","Name","Price","Qty"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);
        refreshTable();
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createTitledBorder("Products"));
        add(sp, BorderLayout.CENTER);

        // table row click -> fill fields
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    txtId.setText(model.getValueAt(r,0).toString());
                    txtName.setText(model.getValueAt(r,1).toString());
                    txtPrice.setText(model.getValueAt(r,2).toString());
                    txtQty.setText(model.getValueAt(r,3).toString());
                }
            }
        });

        // actions
        btnAdd.addActionListener(a -> {
            try {
                String id = must(txtId, "Product ID");
                String name = must(txtName, "Name");
                double price = Double.parseDouble(must(txtPrice, "Price"));
                int qty = Integer.parseInt(must(txtQty, "Quantity"));
                Product p = new Product(id, name, price, qty);
                service.addProduct(p);
                refreshTable();
                clear();
                JOptionPane.showMessageDialog(this, "Product added", "Info", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
        });

        btnUpdate.addActionListener(a -> {
            try {
                String id = must(txtId, "Product ID");
                String name = must(txtName, "Name");
                double price = Double.parseDouble(must(txtPrice, "Price"));
                int qty = Integer.parseInt(must(txtQty, "Quantity"));
                Product p = new Product(id, name, price, qty);
                service.updateProduct(p);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Product updated", "Info", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
        });

        btnDelete.addActionListener(a -> {
            try {
                String id = must(txtId, "Product ID");
                service.deleteProduct(id);
                refreshTable();
                clear();
                JOptionPane.showMessageDialog(this, "Product deleted", "Info", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
        });

        btnClear.addActionListener(a -> clear());
    }

    private JButton coloredButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif", Font.BOLD, 13));
        return b;
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Product p : service.getAllProducts()) {
            model.addRow(new Object[]{p.getId(), p.getProductName(), p.getPrice(), p.getQuantity()});
        }
    }

    private String must(JTextField tf, String label) {
        String s = tf.getText().trim();
        if (s.isEmpty()) throw new IllegalArgumentException(label + " cannot be blank");
        return s;
    }

    private void clear() { txtId.setText(""); txtName.setText(""); txtPrice.setText(""); txtQty.setText(""); }
}
