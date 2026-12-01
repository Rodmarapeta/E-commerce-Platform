package e_commerce_platform.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.List;
import dao.ProductDao;
import e_commerce_platform.Product;

public class inventoryReport extends JFrame implements ActionListener {

    private JLabel store, lblTotalProducts, lblTotalStocks, lblLowStock;
    private DefaultTableModel tableModel;
    private JScrollPane scrollPane;
    private JTable reportTable;
    private ProductDao productDao;
    private JButton btnBack, btnRefresh;

    public inventoryReport() {

        productDao = new ProductDao();

        setTitle("Inventory Report");
        setSize(1000, 800);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        store = new JLabel("Inventory Report");
        store.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
        store.setBounds(50, 20, 300, 40);
        add(store);

        btnBack = new JButton("Back");
        btnBack.setBounds(850, 20, 100, 30);
        add(btnBack);

        lblTotalProducts = new JLabel("Total Products: 0");
        lblTotalProducts.setBounds(50, 90, 250, 30);
        add(lblTotalProducts);

        lblTotalStocks = new JLabel("Total Inventory Items: 0");
        lblTotalStocks.setBounds(350, 90, 250, 30);
        add(lblTotalStocks);

        lblLowStock = new JLabel("Low-Stock Products: 0");
        lblLowStock.setBounds(650, 90, 250, 30);
        add(lblLowStock);

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(50, 145, 150, 35);
        add(btnRefresh);

        tableModel = new DefaultTableModel();
        tableModel.addColumn("Product ID");
        tableModel.addColumn("Product Name");
        tableModel.addColumn("Category");
        tableModel.addColumn("Price");
        tableModel.addColumn("Available Quantity");
        tableModel.addColumn("Status");

        reportTable = new JTable(tableModel);
        scrollPane = new JScrollPane(reportTable);
        scrollPane.setBounds(50, 200, 890, 540);
        add(scrollPane);

        btnBack.addActionListener(this);
        btnRefresh.addActionListener(this);

        loadInventoryReport();
    }

    public void loadInventoryReport() {
        
        tableModel.setRowCount(0);
        List<Product> products = productDao.getAllProducts();

        int totalProducts = 0;
        int totalStocks = 0;
        int lowStock = 0;

        for (Product product : products) {
            String status;

            if (product.getQuantity() <= 5) {
                status = "Low Stock";
                lowStock++;
            } else {
                status = "In Stock";
            }

            tableModel.addRow(new Object[]{ product.getId(), product.getName(), product.getCategory(), product.getPrice(), product.getQuantity(), status });
            totalProducts++;
            totalStocks += product.getQuantity();
        }

        lblTotalProducts.setText("Total Products: " + totalProducts);
        lblTotalStocks.setText("Total Inventory Items: " + totalStocks);
        lblLowStock.setText("Low-Stock Products: " + lowStock);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBack) {
            adminPage admin = new adminPage();
            admin.setVisible(true);
            dispose();

        } else if (e.getSource() == btnRefresh) {
            loadInventoryReport();
            JOptionPane.showMessageDialog(this, "Inventory Report refreshed successfully!");
        }
    }
}
