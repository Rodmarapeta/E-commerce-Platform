package e_commerce_platform.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;

public class adminPage extends JFrame implements ActionListener {

    private JLabel titleLabel, welcomeLabel;
    private JButton productsButton, inventoryButton, inventoryReportButton, salesButton, ordersButton, logoutButton;
    
    public adminPage() {
        
        setTitle("E-Commerce Platform - Admin Dashboard");
        setSize(900, 650);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setBounds(40, 30, 400, 50);
        add(titleLabel);

        welcomeLabel = new JLabel("Welcome, Administrator!");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        welcomeLabel.setBounds(60, 90, 350, 30);
        add(welcomeLabel);

        productsButton = new JButton("Manage Products");
        productsButton.setBounds(50, 160, 350, 90);
        add(productsButton);

        inventoryButton = new JButton("Manage Inventory");
        inventoryButton.setBounds(470, 160, 350, 90);
        add(inventoryButton);

        ordersButton = new JButton("Manage Orders");
        ordersButton.setBounds(50, 280, 350, 90);
        add(ordersButton);

        salesButton = new JButton("Generate Sales Report");
        salesButton.setBounds(470, 280, 350, 90);
        add(salesButton);

        inventoryReportButton = new JButton("View Inventory Report");
        inventoryReportButton.setBounds(260, 400, 350, 90);
        add(inventoryReportButton);

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(680, 530, 140, 35);
        add(logoutButton);

        productsButton.addActionListener(this);
        inventoryButton.addActionListener(this);
        salesButton.addActionListener(this);
        ordersButton.addActionListener(this);
        inventoryReportButton.addActionListener(this);
        logoutButton.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == productsButton) {
            sellProduct product = new sellProduct();
            product.setVisible(true);
            dispose();

        } else if (e.getSource() == inventoryButton) {
            inventory manageInventory = new inventory();
            manageInventory.setVisible(true);
            dispose();

        } else if (e.getSource() == ordersButton) {
            ManageOrdersPage orders = new ManageOrdersPage();
            orders.setVisible(true);
            dispose();

        } else if (e.getSource() == salesButton) {
            salesReport sales = new salesReport();
            sales.setVisible(true);
            dispose();

        } else if (e.getSource() == inventoryReportButton) {
            inventoryReport report = new inventoryReport();
            report.setVisible(true);
            dispose();

        } else if (e.getSource() == logoutButton) {
           int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
            loginPage login = new loginPage();
            login.setVisible(true);
            dispose();

       }
     }
   }   
}