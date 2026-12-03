package e_commerce_platform.ui;

import e_commerce_platform.ProductReview;
import e_commerce_platform.UserSession;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MyReviewsPage extends JFrame implements ActionListener {

    private JLabel titleLabel,emptyLabel;
    private JTable reviewsTable;
    private DefaultTableModel model;
    private JScrollPane scrollPane;
    private JButton backButton,homebtn;

    public MyReviewsPage() {

        setTitle("E-Commerce Platform - My Reviews");
        setSize(1000, 650);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        titleLabel = new JLabel("My Reviews");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setBounds(30, 25, 300, 50);
        add(titleLabel);

        String[] columns = {"Product Name", "Rating", "Your Review"};

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        reviewsTable = new JTable(model);
        reviewsTable.setFont(new Font("Arial", Font.PLAIN, 14));
        reviewsTable.setRowHeight(30);

        scrollPane = new JScrollPane(reviewsTable);
        scrollPane.setBounds(30, 140, 920, 350);
        add(scrollPane);

        emptyLabel = new JLabel("You have not submitted any reviews yet.");
        emptyLabel.setBounds(30, 500, 500, 30);
        add(emptyLabel);

        backButton = new JButton("Back to Profile");
        backButton.setBounds(780, 30, 160, 40);
        backButton.addActionListener(this);
        add(backButton);

        homebtn = new JButton("back to Home");
        homebtn.setBounds(780, 80, 170, 40);
        homebtn.addActionListener(this);
        add(homebtn);

        loadReviews();
    }

    public void loadReviews() {
        model.setRowCount(0);

        String currentUser = UserSession.getUsername();
        List<ProductReview> userReviews = (currentUser != null && !currentUser.trim().isEmpty())
                ? ProductReview.getReviewsByUser(currentUser.trim())
                : ProductReview.getAllReviews();

        for (ProductReview review : userReviews) {
            String starsText = "★".repeat(review.getStars()) + " (" + review.getStars() + "/5)";
            String commentText = (review.getComment() != null && !review.getComment().isEmpty())
                    ? review.getComment()
                    : "(No comment)";

            model.addRow(new Object[]{
                review.getProductName(),
                starsText,
                commentText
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
        } else if (e.getSource() == homebtn) {
            homePage a = new homePage();
            a.setVisible(true);
            this.dispose();
        }
    }
}