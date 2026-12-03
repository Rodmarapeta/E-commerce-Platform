package e_commerce_platform.ui;

import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import dao.ManagesOrderDao;

public class ManageOrdersPage extends JFrame implements ActionListener {

    private JPanel headerPanel;
    private JLabel titleLabel;
    private JTable ordersTable;
    private JScrollPane scrollPane;
    private ManagesOrderDao orderDao;
    private DefaultTableModel model;
    private JButton backButton, viewOrderButton, updateStatusButton, updatePaymentButton;

    public ManageOrdersPage() {

        setTitle("E-Commerce Platform - Manage Orders");
        setSize(1100, 650);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        orderDao = new ManagesOrderDao();

        headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 1100, 100);
        headerPanel.setLayout(null);
        add(headerPanel);

        titleLabel = new JLabel("Manage Orders");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setBounds(30, 25, 400, 50);
        headerPanel.add(titleLabel);

        String[] columns = {
            "Order ID", "Customer", "Address", "Payment Method", "Total Price", "Order Date", "Order Status", "Payment Status"
        };

        model = new DefaultTableModel(columns, 0);

        ordersTable = new JTable(model);
        ordersTable.setFont(new Font("Arial", Font.PLAIN, 12));
        ordersTable.setRowHeight(30);
        ordersTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        scrollPane = new JScrollPane(ordersTable);
        scrollPane.setBounds(20, 140, 1050, 350);
        add(scrollPane);

        loadOrders();

        JLabel emptyLabel = new JLabel("No orders available.");
        emptyLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        emptyLabel.setBounds(30, 500, 300, 30);
        add(emptyLabel);

        backButton = new JButton("Back");
        backButton.setBounds(30, 550, 130, 40);
        backButton.addActionListener(this);
        add(backButton);

        viewOrderButton = new JButton("View Order");
        viewOrderButton.setBounds(500, 550, 150, 40);
        viewOrderButton.addActionListener(this);
        add(viewOrderButton);

        updateStatusButton = new JButton("Update Status");
        updateStatusButton.setBounds(680, 550, 170, 40);
        updateStatusButton.addActionListener(this);
        add(updateStatusButton);

        updatePaymentButton = new JButton("Update Payment");
        updatePaymentButton.setBounds(880, 550, 170, 40);
        updatePaymentButton.addActionListener(this);
        add(updatePaymentButton);
    }

    public void loadOrders() {

        model.setRowCount(0);
        List<Object[]> orders = orderDao.getAllOrders();
        for (Object[] order : orders) {
            model.addRow(order);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            adminPage admin = new adminPage();
            admin.setVisible(true);
            this.dispose();
        } 
        else if (e.getSource() == viewOrderButton) {
            int selectedRow = ordersTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select an order first.");
            
            } else {
                JOptionPane.showMessageDialog(this,
                    "Order ID: " + model.getValueAt(selectedRow, 0)
                    + "\nCustomer: " + model.getValueAt(selectedRow, 1)
                    + "\nAddress: " + model.getValueAt(selectedRow, 2)
                    + "\nPayment Method: " + model.getValueAt(selectedRow, 3)
                    + "\nTotal Price: PHP " + model.getValueAt(selectedRow, 4)
                    + "\nOrder Date: " + model.getValueAt(selectedRow, 5)
                    + "\nOrder Status: " + model.getValueAt(selectedRow, 6)
                    + "\nPayment Status: " + model.getValueAt(selectedRow, 7),
                    "Order Details", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } else if (e.getSource() == updateStatusButton) {
            int selectedRow = ordersTable.getSelectedRow();
            
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select an order first.");
            
            } else {
                String[] statuses = {"Pending", "Processing", "Ready to Ship", "Shipped", "Delivered", "Cancelled"};
                String newStatus = (String) JOptionPane.showInputDialog(this, "Select new order status:", "Update Order Status",
                    JOptionPane.QUESTION_MESSAGE, null, statuses, model.getValueAt(selectedRow, 6));
                
                if (newStatus != null) {
                    int orderId = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());
                    boolean updated = orderDao.updateOrderStatus(orderId, newStatus);
                    
                    if (updated) {
                        model.setValueAt(newStatus, selectedRow, 6);
                        JOptionPane.showMessageDialog(this, "Order status updated successfully!");

                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to update order status. Please try again.");
                    }
                }
            }
        } else if (e.getSource() == updatePaymentButton) {
            int selectedRow = ordersTable.getSelectedRow();
            
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this,"Please select an order first.");
           
            } else {
                String[] paymentStatuses = {"Pending", "Paid"};
                String newPaymentStatus = (String) JOptionPane.showInputDialog(this, "Select new payment status:", "Update Payment Status",
                    JOptionPane.QUESTION_MESSAGE, null, paymentStatuses, model.getValueAt(selectedRow, 7));
               
                if (newPaymentStatus != null) {
                    int orderId = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());
                    boolean updated = orderDao.updatePaymentStatus(orderId,newPaymentStatus);

                    if (updated) {
                        model.setValueAt(newPaymentStatus, selectedRow, 7);
                        JOptionPane.showMessageDialog(this, "Payment status updated successfully!");

                    } else {
                        JOptionPane.showMessageDialog(this,"Failed to update payment status.");
                    }
                }
            }
        }
    }
}