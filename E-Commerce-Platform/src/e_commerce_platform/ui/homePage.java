package e_commerce_platform.ui;

import e_commerce_platform.Cart;
import e_commerce_platform.Product;
import e_commerce_platform.UserSession;
import dao.ProductDao;
import dao.ProductReviewDao;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class homePage extends JFrame implements ActionListener {

    private JLabel shippingLabel, returnLabel, warrantyLabel, storeLabel, categoryLabel, productName, productPrice, productCategory, ratingLabel;
    private JPanel upperPanel, mainPanel, categoryPanel, productPanel, panel;
    private JButton myAccountButton, cartButton, supportButton, trackOrderButton, searchButton, backButton, homeButton, electronicsButton, kitchenButton, 
            fashionButton, applianceButton, personalCareButton, groceriesButton, hardwareButton, hobbiesButton, sportButton, rateButton, addCartButton, orderButton;
    private JComboBox<String> comboBox, sortComboBox;
    private JTextField searchProduct;
    private List<Product> originalProducts = new ArrayList<>();
    private List<Product> allProducts = new ArrayList<>();
    private ProductReviewDao reviewDao = new ProductReviewDao();
    private final Cart cart = UserSession.getCart();

    private final String[] allCat = {"All Categories", "Electronics", "Kitchen and Living", "Fashion and Apparel", "Home Appliances",
        "Personal Care", "Groceries and Supermarket", "Hardware", "Hobbies", "Sport and Outdoor"};

    homePage() {

        setTitle("E-Commerce Platform - Home");
        setSize(1050, 650);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        upperPanel = new JPanel();
        upperPanel.setLayout(null);
        upperPanel.setBounds(0, 0, 1000, 70);
        add(upperPanel);

        shippingLabel = new JLabel("Free Shipping on Orders over 500");
        shippingLabel.setBounds(60, 15, 220, 30);
        upperPanel.add(shippingLabel);

        returnLabel = new JLabel("30 days easy returns");
        returnLabel.setBounds(500, 15, 180, 30);
        upperPanel.add(returnLabel);

        warrantyLabel = new JLabel("1 Year Warranty");
        warrantyLabel.setBounds(820, 15, 150, 30);
        upperPanel.add(warrantyLabel);        

        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBounds(0, 70, 1000, 125);
        add(mainPanel);

        storeLabel = new JLabel("Store");
        storeLabel.setBounds(25, 20, 200, 60);
        storeLabel.setFont(new Font("Arial", Font.BOLD, 40));
        mainPanel.add(storeLabel);

        comboBox = new JComboBox<>(allCat);
        comboBox.setBounds(155, 25, 135, 40);
        mainPanel.add(comboBox);
        comboBox.addActionListener(e -> searchProducts());

        searchProduct = new JTextField();
        searchProduct.setBounds(300, 25, 300, 40);
        mainPanel.add(searchProduct);

        searchButton = new JButton("Search");
        searchButton.setBounds(600, 25, 85, 40);
        mainPanel.add(searchButton);
        searchButton.addActionListener(e -> searchProducts());

        myAccountButton = new JButton("My Account");
        myAccountButton.setBounds(710, 25, 130, 40);
        mainPanel.add(myAccountButton);

        cartButton = new JButton("Cart");
        cartButton.setBounds(850, 25, 130, 40);
        mainPanel.add(cartButton);

        categoryPanel = new JPanel();
        categoryPanel.setLayout(null);
        categoryPanel.setBounds(0, 195, 1000, 95);
        add(categoryPanel);

        homeButton = new JButton("Home");
        homeButton.setBounds(20, 8, 170, 32);
        categoryPanel.add(homeButton);

        categoryLabel = new JLabel("Categories:");
        categoryLabel.setBounds(220, 8, 90, 32);
        categoryPanel.add(categoryLabel);

        electronicsButton = new JButton("Electronics");
        electronicsButton.setBounds(300, 8, 105, 32);
        categoryPanel.add(electronicsButton);

        kitchenButton = new JButton("Kitchen and Living");
        kitchenButton.setBounds(410, 8, 140, 32);
        categoryPanel.add(kitchenButton);

        fashionButton = new JButton("Fashion and Apparel");
        fashionButton.setBounds(555, 8, 145, 32);
        categoryPanel.add(fashionButton);

        applianceButton = new JButton("Home Appliances");
        applianceButton.setBounds(705, 8, 130, 32);
        categoryPanel.add(applianceButton);

        personalCareButton = new JButton("Personal Care");
        personalCareButton.setBounds(840, 8, 115, 32);
        categoryPanel.add(personalCareButton);

        groceriesButton = new JButton("Groceries and Supermarket");
        groceriesButton.setBounds(320, 50, 180, 32);
        categoryPanel.add(groceriesButton);

        hardwareButton = new JButton("Hardware");
        hardwareButton.setBounds(510, 50, 100, 32);
        categoryPanel.add(hardwareButton);

        hobbiesButton = new JButton("Hobbies");
        hobbiesButton.setBounds(620, 50, 95, 32);
        categoryPanel.add(hobbiesButton);

        sportButton = new JButton("Sport and Outdoor");
        sportButton.setBounds(730, 50, 140, 32);
        categoryPanel.add(sportButton);

        JLabel sortLabel = new JLabel("Sort by:");
        sortLabel.setBounds(40, 50, 60, 32);
        categoryPanel.add(sortLabel);

        String[] sortOptions = {"Default Order", "Price: Low to High", "Price: High to Low", "Rating: High to Low", "Rating: Low to High"};

        sortComboBox = new JComboBox<>(sortOptions);
        sortComboBox.setBounds(100, 50, 200, 32);
        categoryPanel.add(sortComboBox);
        sortComboBox.addActionListener(e -> sortProducts());

        electronicsButton.addActionListener(e -> comboBox.setSelectedItem("Electronics"));
        kitchenButton.addActionListener(e -> comboBox.setSelectedItem("Kitchen and Living"));
        fashionButton.addActionListener(e -> comboBox.setSelectedItem("Fashion and Apparel"));
        applianceButton.addActionListener(e -> comboBox.setSelectedItem("Home Appliances"));
        personalCareButton.addActionListener(e -> comboBox.setSelectedItem("Personal Care"));
        groceriesButton.addActionListener(e -> comboBox.setSelectedItem("Groceries and Supermarket"));
        hardwareButton.addActionListener(e -> comboBox.setSelectedItem("Hardware"));
        hobbiesButton.addActionListener(e -> comboBox.setSelectedItem("Hobbies"));
        sportButton.addActionListener( e -> comboBox.setSelectedItem("Sport and Outdoor"));

        productPanel = new JPanel();
        productPanel.setLayout(new GridLayout(0, 4, 15, 15));

        loadProducts();

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setBounds(25, 295, 950, 305);
        add(scrollPane);

        myAccountButton.addActionListener(this);
        cartButton.addActionListener(this);
        homeButton.addActionListener(this);
    }

    public void loadProducts() {

        ProductDao productDao = new ProductDao();
        allProducts = productDao.getAllProducts();
        originalProducts = new ArrayList<>(allProducts);
        sortProducts();
    }

    public void refreshProducts() {
        loadProducts();
    }

    private void sortProducts() {

        allProducts = new ArrayList<>(originalProducts);
        Map<Integer, Double> ratings = new HashMap<>();

        for (Product product : allProducts) {
            ratings.put(product.getId(),reviewDao.getAverageRating(product.getId()));
        }

        Comparator<Product> byPrice = Comparator.comparingDouble(Product::getPrice);
        Comparator<Product> byRating = Comparator.comparingDouble(product -> ratings.getOrDefault(product.getId(), 0.0));

        switch ((String) sortComboBox.getSelectedItem()) {

            case "Price: Low to High" -> allProducts.sort(byPrice);
            case "Price: High to Low" -> allProducts.sort(byPrice.reversed());
            case "Rating: High to Low" -> allProducts.sort(byRating.reversed());
            case "Rating: Low to High" -> allProducts.sort(byRating);
        }
        searchProducts();
    }

    private JPanel createProduct(Product product) {

        panel = new JPanel();
        panel.setLayout(null);
        panel.setPreferredSize(new Dimension(200, 245));
        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        productName = new JLabel(product.getName());
        productName.setBounds(15, 25, 185, 30);
        productName.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(productName);

        productPrice = new JLabel(String.format("₱%,.2f", product.getPrice()));
        productPrice.setBounds(15, 65, 185, 30);
        productPrice.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(productPrice);

        productCategory = new JLabel(product.getCategory());
        productCategory.setBounds(15, 95, 185, 20);
        panel.add(productCategory);

        JLabel stockLabel = new JLabel("Stock: " + product.getQuantity());
        stockLabel.setBounds(15, 115, 185, 20);
        panel.add(stockLabel);

        double averageRating = reviewDao.getAverageRating(product.getId());
        int reviewCount = reviewDao.getReviewCount(product.getId());

        ratingLabel = new JLabel(String.format("★ %.1f (%d reviews)", averageRating, reviewCount));
        ratingLabel.setBounds(15, 140, 185, 25);
        panel.add(ratingLabel);

        rateButton = new JButton("Rate");
        rateButton.setBounds(15, 205, 80, 30);
        panel.add(rateButton);

        rateButton.addActionListener(e -> { ratingProduct rateWindow = new ratingProduct(product, ratingLabel, this);
            rateWindow.setVisible(true);
        });

        addCartButton = new JButton("Add to Cart");
        addCartButton.setBounds(105, 165, 100, 35);
        panel.add(addCartButton);
        addCartButton.addActionListener(e -> {
            String message = cart.addProduct(product) ? product.getName() + " added to cart!" : "No more stock is available for " + product.getName() + ".";
            JOptionPane.showMessageDialog(this, message);
        });

        orderButton = new JButton("Order");
        orderButton.setBounds(15, 165, 80, 35);
        orderButton.putClientProperty("product", product);
        orderButton.addActionListener(this);
        panel.add(orderButton);

        orderButton.addActionListener(e -> {

            if (product.getQuantity() < 1) {
                JOptionPane.showMessageDialog(this, "This product is out of stock.");
                return;
            }

            ordercheckout checkout = new ordercheckout(product);
            checkout.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent event) {
                    loadProducts();
                    setVisible(true);
                }
            });
            setVisible(false);
            checkout.setVisible(true);
        });

        return panel;
    }
    
    
    private Product binarySearchProduct(String keyword) {

        List<Product> sortedProducts = new ArrayList<>(allProducts);

        sortedProducts.sort(Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER));

            int low = 0;
            int high = sortedProducts.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;
            String productName = sortedProducts.get(mid).getName();
            int comparison = productName.compareToIgnoreCase(keyword);

        if (comparison == 0) {
            return sortedProducts.get(mid);
            
        } else if (comparison < 0) {
            low = mid + 1;
            
        } else {
            high = mid - 1;
        }
    }
    return null;
}

    
    private void searchProducts() {
        String keyword = searchProduct.getText().trim();
        String selectedCategory = (String) comboBox.getSelectedItem();
        productPanel.removeAll();

        if (!keyword.isEmpty()) {
            Product foundProduct = binarySearchProduct(keyword);

        if (foundProduct != null) {
            boolean matchesCategory = selectedCategory.equals("All Categories") || foundProduct.getCategory().equalsIgnoreCase(selectedCategory);

        if (matchesCategory) {
            productPanel.add(createProduct(foundProduct));
    }
        } else {

            for (Product product : allProducts) {
                boolean matchesCategory = selectedCategory.equals("All Categories") || product.getCategory().equalsIgnoreCase(selectedCategory);
                boolean matchesKeyword = product.getName().toLowerCase().contains(keyword.toLowerCase());

                if (matchesCategory && matchesKeyword) {
                    productPanel.add(createProduct(product));
                }
            }
        }
    } else {

            for (Product product : allProducts) {
                boolean matchesCategory = selectedCategory.equals("All Categories") || product.getCategory().equalsIgnoreCase(selectedCategory);

            if (matchesCategory) {
                productPanel.add(createProduct(product));
            }
        }
    }
                productPanel.revalidate();
                productPanel.repaint();
}

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == myAccountButton) {

            userProfilePage bisaya = new userProfilePage();
            bisaya.setVisible(true);
            this.dispose();

        } else if (e.getSource() == homeButton) {

            searchProduct.setText("");
            comboBox.setSelectedItem("All Categories");
            searchProducts();

        } else if (e.getSource() == cartButton) {

            ShoppingCartPage ilocano = new ShoppingCartPage(cart);
            ilocano.setVisible(true);
            this.dispose();

        } else if (e.getSource() == supportButton) {

            SupportPage support = new SupportPage();
            support.setVisible(true);
            this.dispose();
        }
    }
}
