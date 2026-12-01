package dao;

import e_commerce_platform.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SalesReportDao {

    public double getTotalSales() {

        double totalSales = 0;
        String query = "SELECT SUM(total_price) AS total_sales FROM orders";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                return totalSales;
            }

            try (PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet result = stmt.executeQuery()) {

                if (result.next()) {
                    totalSales = result.getDouble("total_sales");
                }
            }

        } catch (SQLException e) {
            System.out.println("Failed to get total sales!");
            e.printStackTrace();
        }

        return totalSales;
    }

    public int getTotalOrders() {

        int totalOrders = 0;
        String query = "SELECT COUNT(*) AS total_orders FROM orders";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                return totalOrders;
            }

            try (PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet result = stmt.executeQuery()) {

                if (result.next()) {
                    totalOrders = result.getInt("total_orders");
                }
            }

        } catch (SQLException e) {
            System.out.println("Failed to get total orders!");
            e.printStackTrace();
        }

        return totalOrders;
    }

    public List<Object[]> getSalesPerProduct() {

        List<Object[]> salesList = new ArrayList<>();

        String query = "SELECT product_name, "
                + "SUM(quantity) AS total_quantity, "
                + "SUM(subtotal) AS total_sales "
                + "FROM order_items "
                + "GROUP BY product_id, product_name "
                + "ORDER BY total_sales DESC";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                return salesList;
            }

            try (PreparedStatement stmt = conn.prepareStatement(query);
                 ResultSet result = stmt.executeQuery()) {

                while (result.next()) {

                    Object[] row = {
                        result.getString("product_name"),
                        result.getInt("total_quantity"),
                        result.getDouble("total_sales")
                    };

                    salesList.add(row);
                }
            }

        } catch (SQLException e) {
            System.out.println("Failed to get sales per product!");
            e.printStackTrace();
        }

        return salesList;
    }
}
