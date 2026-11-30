package e_commerce_platform.ui;

import e_commerce_platform.ProductReview;
import e_commerce_platform.UserSession;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MyReviewsPage extends JFrame implements ActionListener {

    private JPanel headerPanel;
    private JLabel titleLabel, emptyLabel;
    private JTable reviewsTable;
    private DefaultTableModel model;
    private JScrollPane scrollPane;
    private JButton backButton,writeReviewButton;

    public MyReviewsPage() {
        setTitle("E-Commerce Platform - My Reviews");
        setSize(1000, 650);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        headerPanel = new JPanel();
        headerPanel.setBounds(0, 0, 1000, 100);
        headerPanel.setLayout(null);
        add(headerPanel);

        titleLabel = new JLabel("My Reviews");
        titleLabel.setBounds(30, 25, 300, 50);
        headerPanel.add(titleLabel);

        String[] columns = {"Product Name", "Rating", "Your Review"};

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        reviewsTable = new JTable(model);
        reviewsTable.setRowHeight(30);

        scrollPane = new JScrollPane(reviewsTable);
        scrollPane.setBounds(30, 140, 920, 350);
        add(scrollPane);

        emptyLabel = new JLabel("You have not submitted any reviews yet.");
        emptyLabel.setBounds(30, 500, 500, 30);
        add(emptyLabel);

        backButton = new JButton("Back to Profile");
        backButton.setBounds(30, 550, 160, 40);
        add(backButton);

        writeReviewButton = new JButton("Write a Review");
        writeReviewButton.setBounds(780, 550, 170, 40);
        add(writeReviewButton);

        loadUserReviews();
        
        writeReviewButton.addActionListener(this);
        backButton.addActionListener(this);
    }

    public void loadUserReviews() {
        model.setRowCount(0);

        String reviewer = (UserSession.getUsername() != null && !UserSession.getUsername().isEmpty())
                ? UserSession.getUsername()
                : "User";

        List<ProductReview> userReviews = ProductReview.getReviewsByUser(reviewer);

        for (ProductReview review : userReviews) {
            String starDisplay = "★".repeat(review.getStars()) + " (" + review.getStars() + "/5)";
            String commentDisplay = review.getComment().isEmpty() ? "(No comment)" : review.getComment();
            model.addRow(new Object[]{
                review.getProductName(),
                starDisplay,
                commentDisplay
            });
        }
        emptyLabel.setVisible(userReviews.isEmpty());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            userProfilePage profile = new userProfilePage();
            profile.setVisible(true);
            this.dispose();
        } else if (e.getSource() == writeReviewButton) {
            homePage home = new homePage();
            home.setVisible(true);
            this.dispose();
        }
    }
}