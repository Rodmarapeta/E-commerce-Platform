package e_commerce_platform.ui;

import e_commerce_platform.DBConnection;
import e_commerce_platform.Encryption;
import e_commerce_platform.UserSession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class loginPage extends JFrame implements ActionListener {

    private JLabel lblTitle, lblEmail, lblPassword, lblNoAccount;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnSignUp;

    public loginPage() {

        setTitle("E-Commerce Platform - Login");
        setSize(1000, 650);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblTitle = new JLabel("E-Commerce Platform");
        lblTitle.setBounds(330, 80, 400, 60);
        lblTitle.setFont(lblTitle.getFont().deriveFont(28f));
        add(lblTitle);

        lblEmail = new JLabel("Email:");
        lblEmail.setBounds(300, 190, 100, 30);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(400, 190, 300, 35);
        add(txtEmail);

        lblPassword = new JLabel("Password:");
        lblPassword.setBounds(300, 250, 100, 30);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(400, 250, 300, 35);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(300, 320, 400, 45);
        add(btnLogin);

        lblNoAccount = new JLabel("No Account?");
        lblNoAccount.setBounds(400, 385, 100, 30);
        add(lblNoAccount);

        btnSignUp = new JButton("Sign Up");
        btnSignUp.setBounds(530, 380, 170, 40);
        add(btnSignUp);

        btnLogin.addActionListener(this);
        btnSignUp.addActionListener(this);
    }

@Override
public void actionPerformed(ActionEvent e) {
    if (e.getSource() == btnLogin) {
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your email.");
            return;
        }

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your password.");
            return;
        }

        UserSession.clearSession();

        String query = "SELECT id, username, email, password, role, delivery_address FROM users WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, email);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    String savedPassword = rs.getString("password");

                    if (Encryption.checkPassword(password, savedPassword)) {

                        int userId = rs.getInt("id");
                        String username = rs.getString("username");
                        String userEmail = rs.getString("email");
                        String role = rs.getString("role");

                        if (role == null) {
                            JOptionPane.showMessageDialog(this, "Invalid account role. Please contact the administrator.");
                            
                        } else if (role.trim().equalsIgnoreCase("ADMIN")) {

                            UserSession.setUser(userId, username, userEmail, "ADMIN");
                            JOptionPane.showMessageDialog(this, "Login Successful!");

                            adminPage admin = new adminPage();
                            admin.setVisible(true);
                            this.dispose();

                        } else if (role.trim().equalsIgnoreCase("USER")) {

                            UserSession.setUser(userId, username, userEmail, "USER");
                            UserSession.setDeliveryAddress(rs.getString("delivery_address"));
                            JOptionPane.showMessageDialog(this, "Login Successful!");

                            homePage home = new homePage();
                            home.setVisible(true);
                            this.dispose();

                        } else {
                            JOptionPane.showMessageDialog(this, "Invalid account role. Please contact the administrator.");
                        }

                    } else {
                        JOptionPane.showMessageDialog(this, "Incorrect password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                    }

                } else {
                    JOptionPane.showMessageDialog(this, "Email not found!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,"Password verification error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }

    } else if (e.getSource() == btnSignUp) {
        registerPage register = new registerPage();
        register.setVisible(true);
        this.dispose();
    }
  }
}
