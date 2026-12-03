package e_commerce_platform.ui;

import e_commerce_platform.DBConnection;
import e_commerce_platform.UserSession;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.*;

public class deliveryAddress extends JFrame implements ActionListener {

    private JLabel lblTitle, lblCurrentAddress, lblAddress;
    private JTextArea txtAddress;
    private JScrollPane scrollAddress;
    private JButton btnSave, btnBack;

    public deliveryAddress() {
        
        setTitle("E-Commerce Platform - Delivery Address");
        setSize(800, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        lblTitle = new JLabel("Delivery Address");
        lblTitle.setBounds(50, 30, 400, 45);
        add(lblTitle);

        String savedAddress = UserSession.getDeliveryAddress();
        lblCurrentAddress = new JLabel("Saved Address: " + (savedAddress.isEmpty() ? "None" : savedAddress));
        lblCurrentAddress.setBounds(50, 90, 680, 25);
        add(lblCurrentAddress);

        lblAddress = new JLabel("Enter Delivery Address:");
        lblAddress.setBounds(50, 130, 250, 30);
        add(lblAddress);

        txtAddress = new JTextArea(savedAddress);
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);

        scrollAddress = new JScrollPane(txtAddress);
        scrollAddress.setBounds(50, 165, 680, 160);
        add(scrollAddress);

        btnBack = new JButton("Back to Profile");
        btnBack.setBounds(50, 355, 170, 40);
        btnBack.addActionListener(this);
        add(btnBack);

        btnSave = new JButton("Save Address");
        btnSave.setBounds(560, 355, 170, 40);
        btnSave.addActionListener(this);
        add(btnSave);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBack) {
            userProfilePage profile = new userProfilePage();
            profile.setVisible(true);
            this.dispose();

        } else if (e.getSource() == btnSave) {
            String address = txtAddress.getText().trim();

            if (address.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a delivery address.", "Input Error", JOptionPane.ERROR_MESSAGE);

                return;
            }
            if (address.codePointCount(0, address.length()) > 255) {
                JOptionPane.showMessageDialog(this, "Please use 255 characters or fewer.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int userId = UserSession.getUserId();
            if (userId <= 0) {
                JOptionPane.showMessageDialog(this, "Please log in to save a delivery address.");
                return;
            }

            String sql = "UPDATE users SET delivery_address = ? WHERE id = ?";
            try (Connection conn = DBConnection.getConnection()) {
                if (conn == null) {
                    JOptionPane.showMessageDialog(this, "Database connection failed.");
                    return;
                }

                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, address);
                    stmt.setInt(2, userId);
                    if (stmt.executeUpdate() == 0) {
                        JOptionPane.showMessageDialog(this, "Unable to update your delivery address.");
                        return;
                    }
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Could not save your delivery address. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            UserSession.setDeliveryAddress(address);
            lblCurrentAddress.setText("Saved Address: " + address);
            JOptionPane.showMessageDialog(this, "Delivery address saved!");
        }
    }
}
