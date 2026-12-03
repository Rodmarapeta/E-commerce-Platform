package e_commerce_platform.ui;

import e_commerce_platform.Product;
import e_commerce_platform.UserSession;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import dao.ProductReviewDao;

public class ratingProduct extends JFrame implements ActionListener {

    private Product product;
    private JLabel ratingLabelToUpdate, lblSelectStars, lblSelectedValue, lblComment, lblTitle, lblProductName, lblProductPrice, lblProductCategory, lblProductStock;
    private JButton[] starButtons = new JButton[5];
    private JTextArea txtComment;
    private JScrollPane scrollComment;
    private JButton btnSubmit, btnCancel, btnback;
    private ProductReviewDao reviewDao = new ProductReviewDao();
    private homePage home;
    private int selectedStars = 0;

    public ratingProduct(Product product) {
        this(product, null, null);
    }

    public ratingProduct(Product product, JLabel ratingLabelToUpdate) {
        this(product, ratingLabelToUpdate, null);
    }

    public ratingProduct(Product product, JLabel ratingLabelToUpdate, homePage home) {

        this.product = product;
        this.ratingLabelToUpdate = ratingLabelToUpdate;
        this.home = home;

        setTitle("Rate Product");
        setSize(800, 800);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        lblTitle = new JLabel("Rate Product");
        lblTitle.setBounds(50, 30, 400, 45);
        add(lblTitle);

        btnback = new JButton("Back");
        btnback.setBounds(650, 30, 100, 45);
        add(btnback);

        String name = (product != null) ? product.getName() : "Sample Product";
        String price = (product != null) ? String.format("₱%,.2f", product.getPrice()) : "₱0.00";
        String category = (product != null) ? product.getCategory() : "General";
        int stock = (product != null) ? product.getQuantity() : 0;

        lblProductName = new JLabel("Product: " + name);
        lblProductName.setBounds(50, 100, 680, 30);
        add(lblProductName);

        lblProductPrice = new JLabel("Price: " + price);
        lblProductPrice.setBounds(50, 140, 320, 25);
        add(lblProductPrice);

        lblProductCategory = new JLabel("Category: " + category);
        lblProductCategory.setBounds(50, 175, 450, 25);
        add(lblProductCategory);

        lblProductStock = new JLabel("Available Stock: " + stock);
        lblProductStock.setBounds(50, 210, 320, 25);
        add(lblProductStock);

        lblSelectStars = new JLabel("Select Rating (1 to 5 Stars):");
        lblSelectStars.setBounds(50, 270, 350, 30);
        add(lblSelectStars);

        for (int i = 0; i < 5; i++) {
            final int starValue = i + 1;

            starButtons[i] = new JButton("★ " + starValue);
            starButtons[i].setFont(new Font("Arial", Font.BOLD, 16));
            starButtons[i].setBounds(50 + (i * 115), 315, 100, 45);
            starButtons[i].setBackground(Color.WHITE);
            starButtons[i].addActionListener(e -> selectStars(starValue));
            add(starButtons[i]);
        }

        lblSelectedValue = new JLabel("Selected: None");
        lblSelectedValue.setBounds(50, 370, 300, 25);
        add(lblSelectedValue);

        lblComment = new JLabel("Write a Review (Optional):");
        lblComment.setBounds(50, 420, 350, 30);
        add(lblComment);

        txtComment = new JTextArea();
        txtComment.setLineWrap(true);
        txtComment.setWrapStyleWord(true);

        scrollComment = new JScrollPane(txtComment);
        scrollComment.setBounds(50, 460, 680, 170);
        add(scrollComment);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(410, 665, 145, 45);
        add(btnCancel);

        btnSubmit = new JButton("Submit Review");
        btnSubmit.setBounds(575, 665, 155, 45);
        add(btnSubmit);

        btnback.addActionListener(this);
        btnCancel.addActionListener(this);
        btnSubmit.addActionListener(this);
    }

    private void selectStars(int stars) {

        selectedStars = stars;
        lblSelectedValue.setText("Selected: " + stars + (stars == 1 ? " Star" : " Stars"));

        for (int i = 0; i < 5; i++) {
            if (i < stars) {
                starButtons[i].setBackground(new Color(255, 215, 0));
            } else {
                starButtons[i].setBackground(Color.WHITE);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCancel) {
            dispose();
        }

        else if (e.getSource() == btnSubmit) {
            if (selectedStars < 1 || selectedStars > 5) {
                JOptionPane.showMessageDialog(this, "Please select a star rating from 1 to 5.", "Rating Required", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (product == null) {
                JOptionPane.showMessageDialog(this, "No product selected to rate.");
                return;
            }

            int userId = UserSession.getUserId();
            if (userId <= 0) {
                JOptionPane.showMessageDialog(this, "Please login first.");
                return;
            }

            String comment = txtComment.getText().trim();
            boolean saved = reviewDao.addReview(product.getId(), userId, selectedStars, comment);

            if (!saved) {
                JOptionPane.showMessageDialog(this, "Failed to save review. Please try again.");
                return;
            }

            double newAverage = reviewDao.getAverageRating(product.getId());
            int newCount = reviewDao.getReviewCount(product.getId());

            if (ratingLabelToUpdate != null) {
                ratingLabelToUpdate.setText(String.format("★ %.1f (%d reviews)", newAverage, newCount));
            }
            JOptionPane.showMessageDialog(this, "Thank you! Your review for " + product.getName() + " has been added to My Reviews.");

            if (home != null) {
                home.refreshProducts();
            }
            dispose();
        }

        else if (e.getSource() == btnback) {
            if (home != null) {
                home.setVisible(true);
          
            } else {
                new homePage().setVisible(true);
            }

            dispose();
        }
    }
}
