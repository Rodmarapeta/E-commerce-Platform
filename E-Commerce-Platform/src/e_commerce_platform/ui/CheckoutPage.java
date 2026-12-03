package e_commerce_platform.ui;

import e_commerce_platform.Cart;
import e_commerce_platform.UserSession;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;
import dao.OrderDao;

public class CheckoutPage extends JFrame implements ActionListener {

    private JLabel titleLabel, nameLabel, addressLabel, orderLabel, totalLabel;
    private JTextField nameField, addressField;
    private JTextArea orderArea;
    private JButton placeOrderButton;
    private JComboBox<String> paymentCombo;
    private final Cart cart;
    private final OrderDao orderDao;

    public CheckoutPage(Cart cart) {
        
        this.cart = cart;
        this.orderDao = new OrderDao();

        setTitle("E-Commerce Platform - Checkout");
        setSize(600, 520);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                returnToCart();
            }
        });
        setLocationRelativeTo(null);
        setLayout(null);

        titleLabel = new JLabel("Checkout");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setBounds(30, 20, 300, 40);
        add(titleLabel);

        nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(30, 90, 150, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(180, 90, 350, 30);
        add(nameField);

        addressLabel = new JLabel("Delivery Address:");
        addressLabel.setBounds(30, 150, 150, 30);
        add(addressLabel);

        addressField = new JTextField(UserSession.getDeliveryAddress());
        addressField.setBounds(180, 150, 350, 30);
        add(addressField);

        JLabel paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setBounds(30, 195, 150, 30);
        add(paymentLabel);

        paymentCombo = new JComboBox<>(new String[] {
            OrderDao.CASH_ON_DELIVERY, OrderDao.ONLINE_PAYMENT
        });
        paymentCombo.setBounds(180, 195, 350, 30);
        paymentLabel.setLabelFor(paymentCombo);
        add(paymentCombo);

        orderLabel = new JLabel("Order Summary:");
        orderLabel.setFont(new Font("Arial", Font.BOLD, 18));
        orderLabel.setBounds(30, 240, 200, 30);
        add(orderLabel);

        orderArea = new JTextArea();
        orderArea.setEditable(false);
        orderArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane orderScroll = new JScrollPane(orderArea);
        orderScroll.setBounds(30, 280, 500, 75);
        add(orderScroll);
        showOrderSummary(orderArea, cart);

        totalLabel = new JLabel("Total: PHP " + String.format("%.2f", cart.getTotalPrice()));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setBounds(30, 370, 250, 30);
        add(totalLabel);

        placeOrderButton = new JButton("Place Order");
        placeOrderButton.setBounds(350, 420, 180, 40);
        add(placeOrderButton);

        placeOrderButton.addActionListener(this);

        JButton backButton = new JButton("Back to Cart");
        backButton.setBounds(30, 420, 150, 40);
        backButton.addActionListener(event -> returnToCart());
        add(backButton);
    }

    private void returnToCart() {
        new ShoppingCartPage(cart).setVisible(true);
        dispose();
    }

    static void showOrderSummary(JTextArea orderArea, Cart cart) {
        orderArea.setText("");
        for (Cart.Item item : cart.getItems()) {
            orderArea.append(String.format("%s x%d - PHP %.2f%n",
                    item.product().getName(), item.quantity(), item.subtotal()));
        }
    }

    static boolean confirmOrder(Component parent, String paymentMethod, double total) {
        String message = String.format("Total: PHP %.2f%nPayment method: %s", total, paymentMethod);
        if (OrderDao.ONLINE_PAYMENT.equals(paymentMethod)) {
            message += "\nThis simulates a payment. No money will be charged.";
        }
        return JOptionPane.showConfirmDialog(parent, message, "Confirm Order",
                JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION;
    }

    static String paymentResult(String paymentMethod) {
        return OrderDao.ONLINE_PAYMENT.equals(paymentMethod)
                ? "Simulated online payment completed." : "Payment is due on delivery.";
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == placeOrderButton) {

            if (nameField.getText().trim().isEmpty()|| addressField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,"Please enter your name and delivery address.");
                
            } else if (cart.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Your cart is empty. Please add a product first.");
                
            } else if (UserSession.getUserId() <= 0) {
                JOptionPane.showMessageDialog(this,"Please login first.");
                
            } else {
                String paymentMethod = (String) paymentCombo.getSelectedItem();
               
                if (confirmOrder(this, paymentMethod, cart.getTotalPrice())) {
                    boolean saved = orderDao.saveOrder(UserSession.getUserId(), nameField.getText().trim(),
                            addressField.getText().trim(), "Not Provided", paymentMethod, cart);

                    if (saved) {
                        JOptionPane.showMessageDialog(this, "Order placed successfully!\n" + paymentResult(paymentMethod));

                        cart.clearCart();
                        homePage home = new homePage();
                        home.setVisible(true);
                        dispose();

                    } else {
                        JOptionPane.showMessageDialog(this, "Unable to place your order.\n"
                                + "One or more products may be out of stock.\nPlease check your cart and try again.",
                                "Order Failed", JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
        }
    }
}