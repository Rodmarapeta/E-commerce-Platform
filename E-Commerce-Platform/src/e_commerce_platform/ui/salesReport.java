package e_commerce_platform.ui;

import dao.SalesReportDao;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class salesReport extends JFrame implements ActionListener {

    private JLabel headerTitle, revlbl, revValuelbl, ordersTitle, ordersValue, productSalesTitle;
    private SalesReportDao salesDao;
    private DefaultTableModel tableModel;
    private JScrollPane scrollPane;
    private JTable salesTable;
    private JButton refreshButton, backButton;

    public salesReport() {

        salesDao = new SalesReportDao();

        setTitle("Sales Report");
        setSize(800, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        headerTitle = new JLabel("SALES MANAGEMENT DASHBOARD");
        headerTitle.setFont(new Font("Arial", Font.BOLD, 24));
        headerTitle.setBounds(30, 20, 500, 40);
        add(headerTitle);

        backButton = new JButton("Back");
        backButton.setBounds(650, 25, 100, 35);
        add(backButton);

        revlbl = new JLabel("TOTAL REVENUE");
        revlbl.setFont(new Font("Arial", Font.BOLD, 16));
        revlbl.setBounds(50, 90, 200, 30);
        add(revlbl);

        revValuelbl = new JLabel();
        revValuelbl.setFont(new Font("Arial", Font.BOLD, 26));
        revValuelbl.setBounds(50, 125, 300, 50);
        add(revValuelbl);

        ordersTitle = new JLabel("TOTAL ORDERS");
        ordersTitle.setFont(new Font("Arial", Font.BOLD, 16));
        ordersTitle.setBounds(420, 90, 200, 30);
        add(ordersTitle);

        ordersValue = new JLabel();
        ordersValue.setFont(new Font("Arial", Font.BOLD, 26));
        ordersValue.setBounds(420, 125, 200, 50);
        add(ordersValue);

        productSalesTitle = new JLabel("SALES PER PRODUCT");
        productSalesTitle.setFont(new Font("Arial", Font.BOLD, 18));
        productSalesTitle.setBounds(50, 200, 300, 30);
        add(productSalesTitle);

        tableModel = new DefaultTableModel();
        tableModel.addColumn("Product Name");
        tableModel.addColumn("Quantity Sold");
        tableModel.addColumn("Total Sales");

        salesTable = new JTable(tableModel);
        salesTable.setRowHeight(25);

        scrollPane = new JScrollPane(salesTable);
        scrollPane.setBounds(50, 240, 700, 240);
        scrollPane.setVisible(true);
        add(scrollPane);

        refreshButton = new JButton("Refresh Report");
        refreshButton.setBounds(50, 500, 180, 40);
        add(refreshButton);

        refreshButton.addActionListener(this);
        backButton.addActionListener(this);

        displayReport();
    }

    public void displayReport() {

        double totalSales = salesDao.getTotalSales();
        int totalOrders = salesDao.getTotalOrders();

        revValuelbl.setText(String.format("PHP %.2f", totalSales));
        ordersValue.setText(String.valueOf(totalOrders));
        tableModel.setRowCount(0);

        for (Object[] row : salesDao.getSalesPerProduct()) {
            tableModel.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == refreshButton) {
            displayReport();
            JOptionPane.showMessageDialog(this, "Sales report updated!");

        } else if (e.getSource() == backButton) {
            adminPage admin = new adminPage();
            admin.setVisible(true);
            dispose();
        }
    }  
}
