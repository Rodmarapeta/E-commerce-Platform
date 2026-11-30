package e_commerce_platform.ui;

import e_commerce_platform.Cart;
import e_commerce_platform.Product;
import e_commerce_platform.ProductReview;
import dao.ProductDao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class homePage extends JFrame implements ActionListener {

    private JLabel shippingLabel, returnLabel, warrantyLabel, storeLabel, categoryLabel;
    private JPanel upperPanel, mainPanel, categoryPanel, productPanel;
    private JButton myAccountButton, cartButton, paymentButton, supportButton, trackOrderButton,
                    searchButton, homeButton, shopButton, electronicsButton, kitchenButton,
                    fashionButton, applianceButton;
    private JComboBox<String> comboBox;
    private JTextField searchProduct;
    private List<Product> allProducts = new ArrayList<>();
    Cart cart = new Cart();

    private final String[] allCat = {
            "All Categories",
            "Electronics",
            "Kitchen and Living",
            "Fashion and Apparel",
            "Home Appliances",
            "Personal Care",
            "Groceries and Supermarket",
            "Hardware",
            "Hobbies",
            "Sport and Outdoor"
    };

    homePage() {

        setTitle("E-Commerce Platform - Home");
        setSize(1050, 650);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        upperPanel = new JPanel();
        upperPanel.setLayout(null);
        upperPanel.setBounds(0, 0, 1000, 70);
        add(upperPanel);

        shippingLabel = new JLabel("Free Shipping on Orders over 500");
        shippingLabel.setBounds(25, 15, 220, 30);
        upperPanel.add(shippingLabel);

        returnLabel = new JLabel("30 days easy returns");
        returnLabel.setBounds(300, 15, 180, 30);
        upperPanel.add(returnLabel);

        warrantyLabel = new JLabel("1 Year Warranty");
        warrantyLabel.setBounds(520, 15, 150, 30);
        upperPanel.add(warrantyLabel);

        supportButton = new JButton("Support");
        supportButton.setBounds(730, 15, 100, 30);
        upperPanel.add(supportButton);

        trackOrderButton = new JButton("Track Order");
        trackOrderButton.setBounds(835, 15, 120, 30);
        upperPanel.add(trackOrderButton);

        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBounds(0, 70, 1000, 125);
        add(mainPanel);

        // Store name
        storeLabel = new JLabel("Store");
        storeLabel.setBounds(25, 20, 180, 60);
        mainPanel.add(storeLabel);

        // All Categories Nung Product
        comboBox = new JComboBox<>(allCat);
        comboBox.setBounds(210, 25, 170, 40);
        mainPanel.add(comboBox);

        // Search bar ng mga product
        searchProduct = new JTextField();
        searchProduct.setBounds(380, 25, 260, 40);
        mainPanel.add(searchProduct);

        searchButton = new JButton("Search");
        searchButton.setBounds(640, 25, 90, 40);
        mainPanel.add(searchButton);

        // My Account button
        myAccountButton = new JButton("My Account");
        myAccountButton.setBounds(740, 25, 110, 40);
        mainPanel.add(myAccountButton);

        //Payment button
        paymentButton = new JButton("Payment");
        paymentButton.setBounds(855, 25, 80, 40);
        mainPanel.add(paymentButton);

        //Cart button
        cartButton = new JButton("Cart");
        cartButton.setBounds(935, 25, 60, 40);
        mainPanel.add(cartButton);

        //Category Panel
        categoryPanel = new JPanel();
        categoryPanel.setLayout(null);
        categoryPanel.setBounds(0, 195, 1000, 55);
        add(categoryPanel);

        homeButton = new JButton("Home");
        homeButton.setBounds(30, 10, 90, 35);
        categoryPanel.add(homeButton);

        shopButton = new JButton("Shop");
        shopButton.setBounds(130, 10, 90, 35);
        categoryPanel.add(shopButton);

        categoryLabel = new JLabel("Categories:");
        categoryLabel.setBounds(250, 10, 90, 35);
        categoryPanel.add(categoryLabel);

        electronicsButton = new JButton("Electronics");
        electronicsButton.setBounds(340, 10, 110, 35);
        categoryPanel.add(electronicsButton);

        kitchenButton = new JButton("Kitchen and Living");
        kitchenButton.setBounds(455, 10, 150, 35);
        categoryPanel.add(kitchenButton);

        fashionButton = new JButton("Fashion and Apparel");
        fashionButton.setBounds(610, 10, 150, 35);
        categoryPanel.add(fashionButton);

        applianceButton = new JButton("Home Appliances");
        applianceButton.setBounds(765, 10, 130, 35);
        categoryPanel.add(applianceButton);

        //Product Panel
        productPanel = new JPanel();
        productPanel.setLayout(new GridLayout(0, 4, 15, 15));

        //Load products 
        loadProducts();

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setBounds(25, 255, 950, 345);
        add(scrollPane);

        //ActionListeners
        supportButton.addActionListener(this);
        trackOrderButton.addActionListener(this);
        comboBox.addActionListener(this);
        searchButton.addActionListener(this);
        myAccountButton.addActionListener(this);
        paymentButton.addActionListener(this);
        cartButton.addActionListener(this);
        homeButton.addActionListener(this);
        shopButton.addActionListener(this);
        electronicsButton.addActionListener(this);
        kitchenButton.addActionListener(this);
        fashionButton.addActionListener(this);
        applianceButton.addActionListener(this);
    }

    public void loadProducts() {
        ProductDao productDao = new ProductDao();
        allProducts = productDao.getAllProducts();
        displayProducts("All Categories");
    }

    private JPanel createProduct(Product product) {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setSize(200, 220);
        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel productName = new JLabel(product.getName());
        productName.setBounds(15, 25, 185, 30);
        panel.add(productName);

        JLabel productPrice = new JLabel(String.format("₱%,.2f", product.getPrice()));
        productPrice.setBounds(15, 65, 185, 30);
        panel.add(productPrice);

        JLabel productCategory = new JLabel(product.getCategory());
        productCategory.setBounds(15, 95, 185, 20);
        panel.add(productCategory);

        double averageRating = ProductReview.getAverageRating(product.getId());
        int reviewCount = ProductReview.getReviewCount(product.getId());
        JLabel ratingLabel = new JLabel(String.format("★ %.1f (%d reviews)", averageRating, reviewCount));
        ratingLabel.setBounds(15, 115, 185, 25);
        panel.add(ratingLabel);

        JButton rateButton = new JButton("Rate");
        rateButton.setBounds(15, 185, 80, 30);
        rateButton.putClientProperty("product", product);
        rateButton.putClientProperty("ratingLabel", ratingLabel);
        panel.add(rateButton);

        JButton addCartButton = new JButton("Add to Cart");
        addCartButton.setBounds(105, 145, 110, 35);
        addCartButton.putClientProperty("product", product);
        panel.add(addCartButton);

        JButton orderButton = new JButton("Order");
        orderButton.setBounds(15, 145, 80, 35);
        orderButton.putClientProperty("product", product);
        panel.add(orderButton);

        rateButton.addActionListener(this);
        addCartButton.addActionListener(this);
        orderButton.addActionListener(this);
        
        return panel;
    }

    private void displayProducts(String selectedCategory) {
        productPanel.removeAll();
        for (Product product : allProducts) {
            if (selectedCategory.equals("All Categories") || product.getCategory().equalsIgnoreCase(selectedCategory)) {
                productPanel.add(createProduct(product));
            }
        }
        productPanel.revalidate();
        productPanel.repaint();
    }

    private void searchProducts() {
        String keyword = searchProduct.getText().trim().toLowerCase();
        String selectedCategory = (String) comboBox.getSelectedItem();
        productPanel.removeAll();

        for (Product product : allProducts) {
            boolean matchesCategory = selectedCategory.equals("All Categories") || product.getCategory().equalsIgnoreCase(selectedCategory);
            boolean matchesKeyword = product.getName().toLowerCase().contains(keyword);

            if (matchesCategory && matchesKeyword) {
                productPanel.add(createProduct(product));
            }
        }
        productPanel.revalidate();
        productPanel.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == homeButton) {
            searchProduct.setText("");
            comboBox.setSelectedItem("All Categories");
            displayProducts("All Categories");
        } else if (e.getSource() == shopButton) {
            userShop shop = new userShop();
            shop.setVisible(true);
            this.dispose();
        } else if (e.getSource() == electronicsButton) {
            comboBox.setSelectedItem("Electronics");
        } else if (e.getSource() == kitchenButton) {
            comboBox.setSelectedItem("Kitchen and Living");
        } else if (e.getSource() == fashionButton) {
            comboBox.setSelectedItem("Fashion and Apparel");
        } else if (e.getSource() == applianceButton) {
            comboBox.setSelectedItem("Home Appliances");
        } else if (e.getSource() == comboBox || e.getSource() == searchButton) {
            searchProducts();
        } else if (e.getSource() == myAccountButton) {
            userProfilePage profile = new userProfilePage();
            profile.setVisible(true);
            this.dispose();
        } else if (e.getSource() == cartButton) {
            ShoppingCartPage cartPage = new ShoppingCartPage(cart);
            cartPage.setVisible(true);
            this.dispose();
        } else if (e.getSource() == paymentButton) {
            CheckoutPage checkout = new CheckoutPage(cart);
            checkout.setVisible(true);
            this.dispose();
        } else if (e.getSource() == supportButton) {
            SupportPage support = new SupportPage();
            support.setVisible(true);
            this.dispose();
        } else if (e.getSource() == trackOrderButton) {
            JOptionPane.showMessageDialog(this, "Order tracking is coming soon.");
        } else if (e.getSource() instanceof JButton) {
            JButton btn = (JButton) e.getSource();
            if ("Rate".equals(btn.getText())) {
                Product selectedProduct = (Product) btn.getClientProperty("product");
                JLabel ratingLabel = (JLabel) btn.getClientProperty("ratingLabel");
                ratingProduct ratePage = new ratingProduct(selectedProduct, ratingLabel);
                ratePage.setVisible(true);
            } else if ("Add to Cart".equals(btn.getText())) {
                Product selectedProduct = (Product) btn.getClientProperty("product");
                cart.addProduct(selectedProduct);
                JOptionPane.showMessageDialog(this, selectedProduct.getName() + " added to cart!");
            } else if ("Order".equals(btn.getText())) {
                Product selectedProduct = (Product) btn.getClientProperty("product");
                ordercheckout checkout = new ordercheckout(selectedProduct);
                checkout.setVisible(true);
            }
        }
    }
}