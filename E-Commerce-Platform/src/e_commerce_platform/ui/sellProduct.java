package e_commerce_platform.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import dao.ProductDao;
import e_commerce_platform.Product;

public class sellProduct extends JFrame implements ActionListener {

    private JLabel lblName, lblPrice, lblQuantity, lblCategory, lblId;
    private JTextField txtName, txtPrice, txtQuantity, txtId, txtSearch;
    private JComboBox<String> comboCategory;
    private JTable productTable;
    private DefaultTableModel tableModel;
    private JScrollPane scrollPane;
    private JButton btnAdd, btnUpdate, btnDelete, btnSearch, btnSelect, btnClear, btnBack;
    private ProductDao dao;

    private String[] allCat = {
        "Electronics", "Kitchen and Living", "Fashion and Apparel", "Home Appliances", "Personal Care", "Groceries and Supermarket", "Hardware", "Hobbies", "Sport and Outdoor"
    };

    public sellProduct() {

        dao = new ProductDao();

        setTitle("Manage Products");
        setSize(900, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);

        lblName = new JLabel("Product Name:");
        lblName.setBounds(30, 80, 120, 30);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(150, 80, 200, 30);
        add(txtName);

        lblPrice = new JLabel("Product Price:");
        lblPrice.setBounds(30, 130, 120, 30);
        add(lblPrice);

        txtPrice = new JTextField();
        txtPrice.setBounds(150, 130, 200, 30);
        add(txtPrice);

        lblQuantity = new JLabel("Quantity:");
        lblQuantity.setBounds(30, 180, 120, 30);
        add(lblQuantity);

        txtQuantity = new JTextField();
        txtQuantity.setBounds(150, 180, 200, 30);
        add(txtQuantity);

        lblCategory = new JLabel("Category:");
        lblCategory.setBounds(30, 230, 120, 30);
        add(lblCategory);

        comboCategory = new JComboBox<>(allCat);
        comboCategory.setBounds(150, 230, 200, 30);
        add(comboCategory);
        
        lblId = new JLabel("Product ID:");
        lblId.setBounds(30, 30, 120, 30);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(150, 30, 200, 30);
        txtId.setEditable(false);
        add(txtId);
        
        txtSearch = new JTextField();
        txtSearch.setBounds(400, 30, 200, 30);
        add(txtSearch);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(620, 30, 100, 30);
        add(btnSearch);

        btnAdd = new JButton("Add Product");
        btnAdd.setBounds(400, 80, 150, 35);
        add(btnAdd);

        btnUpdate = new JButton("Update Product");
        btnUpdate.setBounds(570, 80, 150, 35);
        add(btnUpdate);

        btnDelete = new JButton("Delete Product");
        btnDelete.setBounds(400, 130, 150, 35);
        add(btnDelete);

        btnSelect = new JButton("Select Product");
        btnSelect.setBounds(570, 130, 150, 35);
        add(btnSelect);

        btnClear = new JButton("Clear Fields");
        btnClear.setBounds(480, 180, 150, 35);
        add(btnClear);

        btnBack = new JButton("Back");
        btnBack.setBounds(770, 15, 100, 30);
        add(btnBack);

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Price", "Quantity", "Category"}, 0) {

    @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

        productTable = new JTable(tableModel);
        scrollPane = new JScrollPane(productTable);
        scrollPane.setBounds(30, 280, 820, 380);
        add(scrollPane);

        btnAdd.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        btnSelect.addActionListener(this);
        btnClear.addActionListener(this);
        btnBack.addActionListener(this);
        btnSearch.addActionListener(this);

        loadProducts();
        setVisible(true);
    }

    public void loadProducts() {

        tableModel.setRowCount(0);
        List<Product> products = dao.getAllProducts();

        for (Product product : products) {

            tableModel.addRow(new Object[]{
                product.getId(), product.getName(), product.getPrice(), product.getQuantity(), product.getCategory()
            });
        }
    }
    
    public void searchProducts() {

    String search = txtSearch.getText().trim().toLowerCase();
    tableModel.setRowCount(0);
    List<Product> products = dao.getAllProducts();

    for (Product product : products) {

        if (product.getName().toLowerCase().contains(search)) {

            tableModel.addRow(new Object[]{
                product.getId(), product.getName(), product.getPrice(), product.getQuantity(), product.getCategory()
            });
        }
    }
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No product found.", "Search Result", JOptionPane.INFORMATION_MESSAGE);
    }
}
    
    public void clearFields() {

        txtId.setText("");
        txtSearch.setText("");
        txtName.setText("");
        txtPrice.setText("");
        txtQuantity.setText("");
        comboCategory.setSelectedIndex(0);
        productTable.clearSelection();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAdd) {

            String name = txtName.getText().trim();
            String priceText = txtPrice.getText().trim();
            String quantityText = txtQuantity.getText().trim();
            String category = comboCategory.getSelectedItem().toString();

            if (name.isEmpty() || priceText.isEmpty() || quantityText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                
            } else {
                try {
                    double price = Double.parseDouble(priceText);
                    int quantity = Integer.parseInt(quantityText);

                    if (price <= 0 || quantity < 0) {JOptionPane.showMessageDialog(this, "Price must be greater than 0 and quantity cannot be negative.", "Error", JOptionPane.ERROR_MESSAGE);

                    } else {
                        Product product = new Product(0, name, price, category, quantity);

                        if (dao.addProduct(product)) {
                            JOptionPane.showMessageDialog(this, "Product added successfully!");
                            loadProducts();
                            clearFields();

                        } else {
                            JOptionPane.showMessageDialog(this, "Failed to add product.");
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter valid price and quantity.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (e.getSource() == btnSelect) {
            int selectedRow = productTable.getSelectedRow();

                if (selectedRow != -1) {

                txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
                txtName.setText(tableModel.getValueAt(selectedRow, 1).toString());
                txtPrice.setText(tableModel.getValueAt(selectedRow, 2).toString());
                txtQuantity.setText(tableModel.getValueAt(selectedRow, 3).toString());
                comboCategory.setSelectedItem(tableModel.getValueAt(selectedRow, 4).toString());

            } else {
                JOptionPane.showMessageDialog(this,"Please select a product from the table.");
            }

        } else if (e.getSource() == btnUpdate) {
            int selectedRow = productTable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this,"Please select a product first.");

            } else {

                String name = txtName.getText().trim();
                String priceText = txtPrice.getText().trim();
                String quantityText = txtQuantity.getText().trim();
                String category = comboCategory.getSelectedItem().toString();

                if (name.isEmpty() || priceText.isEmpty() || quantityText.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill all fields.");

                } else {

                    try {

                        int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                        double price = Double.parseDouble(priceText);
                        int quantity = Integer.parseInt(quantityText);

                        if (price <= 0 || quantity < 0) {
                            JOptionPane.showMessageDialog(this,"Invalid price or quantity.");

                        } else {
                            Product product = new Product(id, name, price, category, quantity);

                            if (dao.updateProduct(product)) {
                                JOptionPane.showMessageDialog(this, "Product updated successfully!");
                                loadProducts();
                                clearFields();

                            } else {
                                JOptionPane.showMessageDialog(this, "Failed to update product.");
                            }
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Please enter valid price and quantity.");
                    }
                }
            }
        } else if (e.getSource() == btnDelete) {
            int selectedRow = productTable.getSelectedRow();
            if (selectedRow != -1) {

                int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this product?", "Confirm Delete", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    if (dao.deleteProduct(id)) {
                        JOptionPane.showMessageDialog(this, "Product deleted successfully!");
                        loadProducts();
                        clearFields();
                        
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to delete product.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a product to delete.");
            }

        } else if (e.getSource() == btnClear) {
            clearFields();
            
        } else if (e.getSource() == btnSearch) {
           searchProducts();

        } else if (e.getSource() == btnBack) {
            adminPage admin = new adminPage();
            admin.setVisible(true);
            dispose();
        }
    }
}
