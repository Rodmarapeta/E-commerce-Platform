package e_commerce_platform.ui;

import dao.OrderDao;
import e_commerce_platform.UserSession;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MyOrderPage extends JFrame implements ActionListener {

    private JLabel titleLabel, sectionLabel, emptyLabel;
    private JButton backButton, refreshButton;
    private JTable orderTable;
    private DefaultTableModel tableModel;
    private JScrollPane scrollPane;
    private OrderDao orderDao;

    public MyOrderPage() {

        orderDao = new OrderDao();

        setTitle("E-Commerce Platform - My Orders");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        titleLabel = new JLabel("My Orders");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 35));
        titleLabel.setBounds(40, 20, 400, 50);
        add(titleLabel);

        sectionLabel = new JLabel("Order History");
        sectionLabel.setFont(new Font("Arial", Font.BOLD, 22));
        sectionLabel.setBounds(40, 85, 800, 40);
        add(sectionLabel);

        String[] columns = {"Order ID", "Product Name", "Order Date", "Total Price", "Order Status"};

        tableModel = new DefaultTableModel(columns, 0) {
        @Override
            public boolean isCellEditable(int row, int column) {
            return false;
            }
        };
        orderTable = new JTable(tableModel);
        orderTable.setRowHeight(40);
        orderTable.setFont(new Font("Arial", Font.PLAIN, 13));

        scrollPane = new JScrollPane(orderTable);
        scrollPane.setBounds(40, 145, 900, 280);
        add(scrollPane);

        emptyLabel = new JLabel("No orders found.");
        emptyLabel.setBounds(40, 435, 300, 30);
        add(emptyLabel);

        backButton = new JButton("Back to Profile");
        backButton.setBounds(40, 490, 160, 40);
        add(backButton);

        refreshButton = new JButton("Refresh Orders");
        refreshButton.setBounds(780, 490, 160, 40);
        add(refreshButton);

        backButton.addActionListener(this);
        refreshButton.addActionListener(this);

        loadOrders();
    }

    private void loadOrders() {

        tableModel.setRowCount(0);
        int userId = UserSession.getUserId();
        System.out.println("Logged in User ID: " + userId);

    if (userId <= 0) {
        emptyLabel.setText("Please login first.");
        return;
    }

    List<Object[]> orders = orderDao.getOrdersByUserId(userId);

    for (Object[] order : orders) {
        System.out.println("Order ID: " + order[0]);
        System.out.println("Product Name: " + order[1]);

        tableModel.addRow(order);
    }
    emptyLabel.setVisible(orders.isEmpty());
} 

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == backButton) {
            userProfilePage profile = new userProfilePage();
            profile.setVisible(true);
            dispose();
        }

        else if (e.getSource() == refreshButton) {
            loadOrders();
            JOptionPane.showMessageDialog(this, "Orders refreshed!");
        }
    }
}
