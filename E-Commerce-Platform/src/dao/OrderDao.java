package dao;

import e_commerce_platform.Cart;
import e_commerce_platform.DBConnection;
import e_commerce_platform.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    public static final String CASH_ON_DELIVERY = "Cash on Delivery";
    public static final String ONLINE_PAYMENT = "Online Payment";

    public boolean saveOrder(int userId, String customerName, String address, String contact,String paymentMethod, Cart cart) {
        List<Cart.Item> items = cart.getItems().stream().sorted(Comparator.comparingInt(item -> item.product().getId())).toList();
        if (userId <= 0 || items.isEmpty()) {
            return false;
        }

        String stockQuery = "UPDATE products SET quantity = quantity - ? WHERE id = ? AND quantity >= ?";
        String orderQuery = "INSERT INTO orders (user_id, customer_name, address, contact, " + "payment_method, total_price, order_status, payment_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String itemQuery = "INSERT INTO order_items (order_id, product_id, product_name, " + "price, quantity, subtotal) VALUES (?, ?, ?, ?, ?, ?)";
        boolean committed = false;
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return false;
            }
            conn.setAutoCommit(false);

            try {
                try (PreparedStatement stockStatement = conn.prepareStatement(stockQuery);
                        PreparedStatement orderStatement = conn.prepareStatement(orderQuery, PreparedStatement.RETURN_GENERATED_KEYS);
                        PreparedStatement itemStatement = conn.prepareStatement(itemQuery)) {

                    for (Cart.Item item : items) {
                        stockStatement.setInt(1, item.quantity());
                        stockStatement.setInt(2, item.product().getId());
                        stockStatement.setInt(3, item.quantity());
                        if (stockStatement.executeUpdate() != 1) {
                            conn.rollback();
                            return false;
                        }
                    }

                    orderStatement.setInt(1, userId);
                    orderStatement.setString(2, customerName);
                    orderStatement.setString(3, address);
                    orderStatement.setString(4, contact);
                    orderStatement.setString(5, paymentMethod);
                    orderStatement.setDouble(6, items.stream().mapToDouble(Cart.Item::subtotal).sum());
                    orderStatement.setString(7, "Processing");
                    orderStatement.setString(8, ONLINE_PAYMENT.equals(paymentMethod) ? "Paid" : "Pending");
                    orderStatement.executeUpdate();

                    try (ResultSet result = orderStatement.getGeneratedKeys()) {
                        if (!result.next()) {
                            conn.rollback();
                            return false;
                        }
                        int orderId = result.getInt(1);
                        for (Cart.Item item : items) {
                            Product product = item.product();
                            itemStatement.setInt(1, orderId);
                            itemStatement.setInt(2, product.getId());
                            itemStatement.setString(3, product.getName());
                            itemStatement.setDouble(4, product.getPrice());
                            itemStatement.setInt(5, item.quantity());
                            itemStatement.setDouble(6, item.subtotal());
                            itemStatement.executeUpdate();
                        }
                    }
                }
                conn.commit();
                committed = true;
            } catch (SQLException ex) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackError) {
                    ex.addSuppressed(rollbackError);
                }
                throw ex;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return committed;
        
    } public List<Object[]> getOrdersByUserId(int userId) {

        List<Object[]> orders = new ArrayList<>();

                String query = "SELECT o.order_id, "
                            + "GROUP_CONCAT(oi.product_name SEPARATOR ', ') AS products, "
                            + "o.order_date, o.total_price, o.order_status "
                            + "FROM orders o "
                            + "LEFT JOIN order_items oi ON o.order_id = oi.order_id "
                            + "WHERE o.user_id = ? "
                            + "GROUP BY o.order_id, o.order_date, o.total_price, o.order_status "
                            + "ORDER BY o.order_date DESC";

                try (Connection conn = DBConnection.getConnection();
                    PreparedStatement ps = conn.prepareStatement(query)) {

                    ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Object[] row = {
                            rs.getInt("order_id"),rs.getString("products"), rs.getTimestamp("order_date"), rs.getDouble("total_price"), rs.getString("order_status")
                };
                orders.add(row);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return orders;
 }
} 