import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CustomerForm extends JFrame {
    private CustomerService service;
    private JTextField txtId, txtName, txtEmail;
    private DefaultTableModel model;

    public CustomerForm(CustomerService service) {
        this.service = service;
        setTitle(" Manage Customers");
        setSize(760, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(); header.setBackground(new Color(241,148,138));
        JLabel h = new JLabel("Manage Customers"); h.setForeground(Color.WHITE); h.setFont(new Font("SansSerif", Font.BOLD, 20));
        header.add(h); add(header, BorderLayout.NORTH);

        JPanel left = new JPanel(new GridLayout(4,2,8,8));
        left.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        left.setBackground(new Color(255,243,236));
        txtId = new JTextField(); txtName = new JTextField(); txtEmail = new JTextField();
        left.add(new JLabel("Customer ID:")); left.add(txtId);
        left.add(new JLabel("Name:")); left.add(txtName);
        left.add(new JLabel("Email:")); left.add(txtEmail);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        JButton btnAdd = coloredButton("Add", new Color(46,204,113));
        JButton btnUpdate = coloredButton("Update", new Color(52,152,219));
        JButton btnDelete = coloredButton("Delete", new Color(231,76,60));
        JButton btnClear = coloredButton("Clear", new Color(155,89,182));
        btnPanel.add(btnAdd); btnPanel.add(btnUpdate); btnPanel.add(btnDelete); btnPanel.add(btnClear);
        left.add(new JLabel()); left.add(btnPanel);

        add(left, BorderLayout.WEST);

        model = new DefaultTableModel(new String[]{"ID","Name","Email"},0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        JTable table = new JTable(model); refreshTable();
        JScrollPane sp = new JScrollPane(table); sp.setBorder(BorderFactory.createTitledBorder("Customers"));
        add(sp, BorderLayout.CENTER);

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    txtId.setText(model.getValueAt(r,0).toString());
                    txtName.setText(model.getValueAt(r,1).toString());
                    txtEmail.setText(model.getValueAt(r,2).toString());
                }
            }
        });

        btnAdd.addActionListener(a -> {
            try {
                String id = must(txtId,"Customer ID");
                String name = must(txtName,"Name");
                String email = txtEmail.getText().trim();
                Customer c = new Customer(id, name, email);
                service.addCustomer(c);
                refreshTable(); clear();
                JOptionPane.showMessageDialog(this,"Customer added","Info",JOptionPane.INFORMATION_MESSAGE);
            } catch(Exception ex){ JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
        });

        btnUpdate.addActionListener(a -> {
            try {
                String id = must(txtId,"Customer ID");
                String name = must(txtName,"Name");
                String email = txtEmail.getText().trim();
                Customer c = new Customer(id, name, email);
                service.updateCustomer(c); refreshTable();
                JOptionPane.showMessageDialog(this,"Customer updated","Info",JOptionPane.INFORMATION_MESSAGE);
            } catch(Exception ex){ JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
        });

        btnDelete.addActionListener(a -> {
            try {
                String id = must(txtId,"Customer ID");
                service.deleteCustomer(id); refreshTable(); clear();
                JOptionPane.showMessageDialog(this,"Customer deleted","Info",JOptionPane.INFORMATION_MESSAGE);
            } catch(Exception ex){ JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
        });

        btnClear.addActionListener(a -> clear());
    }

    private JButton coloredButton(String text, Color bg) {
        JButton b = new JButton(text); b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif", Font.BOLD, 13)); return b;
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Customer c : service.getAllCustomers()) model.addRow(new Object[]{c.getId(), c.getCustomerName(), c.getEmail()});
    }

    private String must(JTextField tf, String label) { String s = tf.getText().trim(); if (s.isEmpty()) throw new IllegalArgumentException(label + " cannot be blank"); return s; }
    private void clear() { txtId.setText(""); txtName.setText(""); txtEmail.setText(""); }
}
 