package e_commerce_platform;

import java.util.ArrayList;
import java.util.List;

public class ProductReview {

    private int productId;
    private String productName;
    private String reviewer;
    private int stars;
    private String comment;

    private static final List<ProductReview> reviews = new ArrayList<>();
    public ProductReview(int productId, String reviewer, int stars, String comment) {
        this(productId, "Product #" + productId, reviewer, stars, comment);
    }
    public ProductReview(int productId, String productName, String reviewer, int stars, String comment) {
        this.productId = productId;
        this.productName = productName;
        this.reviewer = reviewer;
        this.stars = stars;
        this.comment = (comment != null) ? comment : "";
    }
    public int getProductId() {
        return productId;
    }
    public String getProductName() {
        return productName;
    }
    public String getReviewer() {
        return reviewer;
    }
    public int getStars() {
        return stars;
    }
    public String getComment() {
        return comment;
    }
    public static void addReview(ProductReview review) {
        if (review != null && review.getStars() >= 1 && review.getStars() <= 5) {
            reviews.add(review);
        }
    }
    public static double getAverageRating(int productId) {
        int totalStars = 0;
        int count = 0;
        for (ProductReview review : reviews) {
            if (review.getProductId() == productId) {
                totalStars += review.getStars();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return (double) totalStars / count;
    }

    public static int getReviewCount(int productId) {
        int count = 0;
        for (ProductReview review : reviews) {
            if (review.getProductId() == productId) {
                count++;
            }
        }
        return count;
    }
    
    public static List<ProductReview> getReviewsForProduct(int productId) {
        List<ProductReview> result = new ArrayList<>();
        for (ProductReview review : reviews) {
            if (review.getProductId() == productId) {
                result.add(review);
            }
        }
        return result;
    }

    public static List<ProductReview> getReviewsByUser(String reviewerName) {
        List<ProductReview> result = new ArrayList<>();
        for (ProductReview review : reviews) {
            if (reviewerName != null && reviewerName.equalsIgnoreCase(review.getReviewer())) {
                result.add(review);
            }
        }
        return result;
    }

    public static List<ProductReview> getAllReviews() {
        return new ArrayList<>(reviews);
    }
}