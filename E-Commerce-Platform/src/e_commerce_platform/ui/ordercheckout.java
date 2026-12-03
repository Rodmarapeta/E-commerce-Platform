package e_commerce_platform.ui;

import dao.OrderDao;
import e_commerce_platform.Cart;
import e_commerce_platform.Product;
import e_commerce_platform.UserSession;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import javax.swing.*;

public class ordercheckout extends JFrame implements ActionListener {

    private JLabel titleLabel, nameLabel, addressLabel, quantityLabel, paymentLabel,orderLabel, totalLabel;
    private JTextField nameField, addressField;
    private JSpinner quantitySpinner;
    private JComboBox<String> paymentCombo;
    private JTextArea orderArea;
    private JButton placeOrderButton;

    private final Cart cart;
    private final Product singleProduct;
    private final OrderDao orderDao;

    public ordercheckout(Product selectedProduct) {
        this(new Cart(), selectedProduct);
    }

    public ordercheckout(Cart cart) {
        this(cart, null);
    }

    private ordercheckout(Cart cart, Product selectedProduct) {
        this.cart = (cart != null) ? cart : new Cart();
        this.singleProduct = selectedProduct;
        if (selectedProduct != null) {
            this.cart.addProduct(selectedProduct);
        }
        this.orderDao = new OrderDao();
        initComponents();
        refreshOrderSummary();
    }

    private void initComponents() {
        setTitle("Order Checkout");
        setSize(600, 610);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        titleLabel = new JLabel("Order Checkout");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setBounds(30, 20, 300, 40);
        add(titleLabel);

        nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(30, 80, 150, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(180, 80, 350, 30);
        add(nameField);

        addressLabel = new JLabel("Delivery Address:");
        addressLabel.setBounds(30, 125, 150, 30);
        add(addressLabel);

        addressField = new JTextField(UserSession.getDeliveryAddress());
        addressField.setBounds(180, 125, 350, 30);
        add(addressField);

        if (singleProduct != null) {
            quantityLabel = new JLabel("Quantity:");
            quantityLabel.setBounds(30, 170, 150, 30);
            add(quantityLabel);

            int availableStock = singleProduct.getQuantity();
            quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, Math.max(1, availableStock), 1));
            quantitySpinner.setBounds(180, 170, 100, 30);
            quantitySpinner.setEnabled(availableStock > 0);
            quantityLabel.setLabelFor(quantitySpinner);
            quantitySpinner.addChangeListener(e -> {
                cart.setQuantity(singleProduct, (int) quantitySpinner.getValue());
                refreshOrderSummary();
            });
            add(quantitySpinner);
        }

        paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setBounds(30, 215, 150, 30);
        add(paymentLabel);

        paymentCombo = new JComboBox<>(new String[] {
            OrderDao.CASH_ON_DELIVERY, OrderDao.ONLINE_PAYMENT
        });
        paymentLabel.setLabelFor(paymentCombo);
        paymentCombo.setBounds(180, 215, 220, 30);
        add(paymentCombo);

        orderLabel = new JLabel("Order Summary:");
        orderLabel.setFont(new Font("Arial", Font.BOLD, 18));
        orderLabel.setBounds(30, 260, 200, 30);
        add(orderLabel);

        orderArea = new JTextArea();
        orderArea.setEditable(false);
        orderArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane orderScroll = new JScrollPane(orderArea);
        orderScroll.setBounds(30, 295, 500, 110);
        add(orderScroll);

        totalLabel = new JLabel("Total: PHP 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setBounds(30, 420, 350, 30);
        add(totalLabel);

        placeOrderButton = new JButton("Place Order");
        placeOrderButton.setBounds(350, 480, 180, 40);
        placeOrderButton.addActionListener(this);
        add(placeOrderButton);
    }

    private void refreshOrderSummary() {
        CheckoutPage.showOrderSummary(orderArea, cart);
        totalLabel.setText("Total: PHP " + String.format("%.2f", cart.getTotalPrice()));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == placeOrderButton) {
            String customerName = nameField.getText().trim();
            String deliveryAddress = addressField.getText().trim();
            String paymentMethod = (String) paymentCombo.getSelectedItem();
            if (quantitySpinner != null) {
                try {
                    quantitySpinner.commitEdit();
                } catch (ParseException ex) {
                    JOptionPane.showMessageDialog(this, "Enter a quantity within available stock.");
                    return;
                }
            }

            if (customerName.isEmpty() || deliveryAddress.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your name and delivery address.");
            } else if (cart.isEmpty()) {
                JOptionPane.showMessageDialog(this, "There are no available products to order.");
            } else if (UserSession.getUserId() <= 0) {
                JOptionPane.showMessageDialog(this, "Please login first.");
            } else {
                if (CheckoutPage.confirmOrder(this, paymentMethod, cart.getTotalPrice())) {
                    boolean saved = orderDao.saveOrder(
                        UserSession.getUserId(),
                        customerName,
                        deliveryAddress,
                        "Not Provided",
                        paymentMethod,
                        cart
                    );

                    if (saved) {
                        UserSession.setDeliveryAddress(deliveryAddress);
                        JOptionPane.showMessageDialog(
                            this,
                            "Order placed successfully!\n" + CheckoutPage.paymentResult(paymentMethod)
                        );

                        cart.clearCart();

                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to save your order. Please try again.");
                    }
                }
            }
        }
    }
}