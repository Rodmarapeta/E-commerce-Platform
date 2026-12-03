package e_commerce_platform.ui;

import e_commerce_platform.DBConnection;
import e_commerce_platform.Encryption;
import e_commerce_platform.UserSession;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.*;

public class userAccountSettings extends JFrame implements ActionListener {

    private JLabel lblTitle, lblUsername, lblEmail, lblNewPassword, lblConfirmPassword;
    private JTextField txtUsername, txtEmail;
    private JPasswordField txtNewPassword, txtConfirmPassword;
    private JButton btnSave, btnBack;

    public userAccountSettings() {
        setTitle("E-Commerce Platform - Account Settings");
        setSize(800, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        lblTitle = new JLabel("Account Settings");
        lblTitle.setBounds(50, 30, 400, 45);
        add(lblTitle);

        lblUsername = new JLabel("Username:");
        lblUsername.setBounds(50, 110, 160, 30);
        add(lblUsername);

        txtUsername = new JTextField(UserSession.getUsername() != null ? UserSession.getUsername() : "");
        txtUsername.setBounds(220, 110, 450, 35);
        add(txtUsername);

        lblEmail = new JLabel("Email:");
        lblEmail.setBounds(50, 165, 160, 30);
        add(lblEmail);

        txtEmail = new JTextField(UserSession.getEmail() != null ? UserSession.getEmail() : "");
        txtEmail.setBounds(220, 165, 450, 35);
        add(txtEmail);

        lblNewPassword = new JLabel("New Password:");
        lblNewPassword.setBounds(50, 220, 165, 30);
        add(lblNewPassword);

        txtNewPassword = new JPasswordField();
        txtNewPassword.setBounds(220, 220, 450, 35);
        add(txtNewPassword);

        lblConfirmPassword = new JLabel("Confirm Password:");
        lblConfirmPassword.setBounds(50, 275, 165, 30);
        add(lblConfirmPassword);

        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setBounds(220, 275, 450, 35);
        add(txtConfirmPassword);

        btnBack = new JButton("Back to Profile");
        btnBack.setBounds(50, 345, 170, 40);
        btnBack.addActionListener(this);
        add(btnBack);

        btnSave = new JButton("Save Changes");
        btnSave.setBounds(500, 345, 170, 40);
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
            String newUsername = txtUsername.getText().trim();
            String newEmail = txtEmail.getText().trim();
            String newPassword = new String(txtNewPassword.getPassword());
            String confirmPassword = new String(txtConfirmPassword.getPassword());
            int userId = UserSession.getUserId();

            if (userId <= 0) {
                JOptionPane.showMessageDialog(this, "Please login first.");
                return;
            }

            if (newUsername.isEmpty() || newEmail.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter both username and email.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            boolean changingPassword = !newPassword.isEmpty() || !confirmPassword.isEmpty();
            String hashedPassword = null;

            if (changingPassword) {
                if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Please fill out both new password and confirm password.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                if (!newPassword.equals(confirmPassword)) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Passwords do not match.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                try {
                    hashedPassword = Encryption.securePassword(newPassword);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Failed to secure password: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
            }

            String sql = changingPassword
                    ? "UPDATE users SET username = ?, email = ?, password = ? WHERE id = ?"
                    : "UPDATE users SET username = ?, email = ? WHERE id = ?";

            try (Connection conn = DBConnection.getConnection()) {
                if (conn == null) {
                    JOptionPane.showMessageDialog(this, "Database connection failed.");
                    return;
                }

                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, newUsername);
                    stmt.setString(2, newEmail);
                    if (changingPassword) {
                        stmt.setString(3, hashedPassword);
                        stmt.setInt(4, userId);
                    } else {
                        stmt.setInt(3, userId);
                    }

                    int updated = stmt.executeUpdate();
                    if (updated > 0) {
                        UserSession.setUser(userId, newUsername, newEmail, UserSession.getRole());
                        txtNewPassword.setText("");
                        txtConfirmPassword.setText("");
                        JOptionPane.showMessageDialog(this, "Account details updated successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Unable to update account details.");
                    }
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Could not save changes (username or email may already be in use): " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
