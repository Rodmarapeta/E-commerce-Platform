package e_commerce_platform.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import dao.ProductDao;
import e_commerce_platform.Product;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class inventory extends JFrame implements ActionListener {

    private JLabel lblId, lblName, lblQuantity;
    private JTextField txtId, txtName, txtQuantity, txtSearch;
    private JTable productTable;
    private DefaultTableModel tableModel;
    private JScrollPane scrollPane;
    private JButton btnback, btnUpdate, btnClear, btnSelect, btnSearch, btnLowStock, btnRefresh;

    public inventory() {

        setTitle("Inventory Management System");
        setSize(850, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        btnback = new JButton("Back");
        btnback.setBounds(710, 20, 100, 30);
        add(btnback);

        lblId = new JLabel("Product ID:");
        lblId.setBounds(30, 120, 100, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(130, 120, 180, 25);
        txtId.setEditable(false);
        add(txtId);

        lblName = new JLabel("Product Name:");
        lblName.setBounds(30, 160, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(130, 160, 180, 25);
        txtName.setEditable(false);
        add(txtName);

        lblQuantity = new JLabel("Available Quantity:");
        lblQuantity.setBounds(30, 200, 110, 25);
        add(lblQuantity);

        txtQuantity = new JTextField();
        txtQuantity.setBounds(145, 200, 165, 25);
        txtQuantity.setEditable(false);
        add(txtQuantity);

        btnSelect = new JButton("Select");
        btnSelect.setBounds(30, 250, 90, 30);
        add(btnSelect);

        btnUpdate = new JButton("Update Quantity");
        btnUpdate.setBounds(130, 250, 180, 30);
        add(btnUpdate);

        btnClear = new JButton("Clear");
        btnClear.setBounds(30, 290, 90, 30);
        add(btnClear);

        txtSearch = new JTextField();
        txtSearch.setBounds(340, 65, 350, 30);
        add(txtSearch);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(700, 65, 110, 30);
        add(btnSearch);

       
    String[] columns = {"ID", "Name", "Price", "Available Quantity", "Category"};

        tableModel = new DefaultTableModel(columns, 0);

        productTable = new JTable(tableModel);
        scrollPane = new JScrollPane(productTable);
        scrollPane.setBounds(340, 110, 470, 400);
        add(scrollPane);

        btnLowStock = new JButton("Low Stock");
        btnLowStock.setBounds(340, 525, 120, 30);
        add(btnLowStock);

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(470, 525, 120, 30);
        add(btnRefresh);

        btnback.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnClear.addActionListener(this);
        btnSelect.addActionListener(this);
        btnSearch.addActionListener(this);
        btnLowStock.addActionListener(this);
        btnRefresh.addActionListener(this);
        txtSearch.addActionListener(this);

        loadProducts();
}

    public void loadProducts() {

        ProductDao dao = new ProductDao();
         List<Product> products = dao.getAllProducts();

         tableModel.setRowCount(0);

        for (Product product : products) {

           Object[] row = {
               product.getId(),product.getName(), product.getPrice(), product.getQuantity(), product.getCategory()
        };

        tableModel.addRow(row);
    }
}

    public void searchProducts() {

        String keyword = txtSearch.getText().trim().toLowerCase();

        ProductDao dao = new ProductDao();
        List<Product> products = dao.getAllProducts();

        tableModel.setRowCount(0);

        for (Product product : products) {

            if (product.getName().toLowerCase().contains(keyword)) {

               Object[] row = {
                   product.getId(),product.getName(), product.getPrice(), product.getQuantity(), product.getCategory()
            };

            tableModel.addRow(row);
        }
    }
            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No matching product found.");
    }
}

        public void lowStockProducts() {

        ProductDao dao = new ProductDao();
        List<Product> products = dao.getAllProducts();

        tableModel.setRowCount(0);

          for (Product product : products) {

             if (product.getQuantity() <= 5) {

               Object[] row = {
                   product.getId(), product.getName(), product.getPrice(), product.getQuantity(), product.getCategory()
            };

            tableModel.addRow(row);
        }
    }
            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No low-stock products found.");
    }
}

    @Override
      public void actionPerformed(ActionEvent e) {
         if (e.getSource() == btnSelect) {

         int selectedRow = productTable.getSelectedRow();

         if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product from the table.");

        } else {
            txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtName.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtQuantity.setText(tableModel.getValueAt(selectedRow, 3).toString());
        }
    } else if (e.getSource() == btnUpdate) {
        try {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a product first.");
                return;
            }

            String input = JOptionPane.showInputDialog(this, "Enter new quantity:");
            if (input == null) {
                return;
            }

            int id = Integer.parseInt(txtId.getText());
            int quantity = Integer.parseInt(input);
            if (quantity < 0) {
                JOptionPane.showMessageDialog(this, "Quantity cannot be negative.");
                return;
            }

            ProductDao dao = new ProductDao();
            List<Product> products = dao.getAllProducts();

            for (Product product : products) {

                if (product.getId() == id) {
                    product.setQuantity(quantity);

                    if (dao.updateProduct(product)) {
                        JOptionPane.showMessageDialog(this, "Quantity updated successfully!");
                        loadProducts();

                        txtId.setText("");
                        txtName.setText("");
                        txtQuantity.setText("");

                    } else {
                        JOptionPane.showMessageDialog(this, "Quantity update failed.");
                    }
                    break;
                }
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid quantity.");
        }
    }else if (e.getSource() == btnSearch || e.getSource() == txtSearch) {
        searchProducts();
        
    }else if (e.getSource() == btnLowStock) {
        lowStockProducts();
        
    }else if (e.getSource() == btnRefresh) {
        loadProducts();

        txtSearch.setText("");
        txtId.setText("");
        txtName.setText("");
        txtQuantity.setText("");

        productTable.clearSelection();
        JOptionPane.showMessageDialog(this, "Inventory refreshed!");
        
    }else if (e.getSource() == btnClear) {

        txtId.setText("");
        txtName.setText("");
        txtQuantity.setText("");
        txtSearch.setText("");

        productTable.clearSelection();
        loadProducts();
        
    }else if (e.getSource() == btnback) {
        adminPage admin = new adminPage();
        admin.setVisible(true);
        this.dispose();
    }
  }
}

