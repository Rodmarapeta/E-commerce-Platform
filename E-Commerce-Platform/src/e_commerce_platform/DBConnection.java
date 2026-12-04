package e_commerce_platform;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;

public class DBConnection {

    private static final String PORT = System.getenv().getOrDefault("ECOMMERCE_DB_PORT", "3306");
    private static final String URL = "jdbc:mysql://localhost:" + PORT + "/";
    private static final String USER = System.getenv().getOrDefault("ECOMMERCE_DB_USER", "root");
    private static final String PASS = System.getenv().getOrDefault("ECOMMERCE_DB_PASSWORD", "");

    private static final String CREATE_USERS_TABLE = "CREATE TABLE IF NOT EXISTS users ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "username VARCHAR(50) NOT NULL UNIQUE, "
            + "email VARCHAR(100) NOT NULL UNIQUE, "
            + "password VARCHAR(255) NOT NULL, "
            + "delivery_address VARCHAR(255), "
            + "`role` VARCHAR(20) NOT NULL DEFAULT 'User'"
            + ") ENGINE=InnoDB";

    public static void createDatabase() {

        String query = "CREATE DATABASE IF NOT EXISTS e_commerce_db";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(query);
            System.out.println("E-Commerce database is ready!");

        } catch (SQLException e) {
            System.out.println("Database creation failed!");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {

        try {
            Connection conn = DriverManager.getConnection(URL + "e_commerce_db", USER, PASS);
            System.out.println("Connected to E-Commerce database!");
            return conn;

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
            return null;
        }
    }

    public static void createTables() {

        String[] tables = {
            CREATE_USERS_TABLE,
            "CREATE TABLE IF NOT EXISTS products ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "name VARCHAR(100) NOT NULL, "
            + "price DECIMAL(10,2) NOT NULL, "
            + "category VARCHAR(100) NOT NULL, "
            + "quantity INT NOT NULL DEFAULT 0"
            + ") ENGINE=InnoDB",

            "CREATE TABLE IF NOT EXISTS orders ("
            + "order_id INT AUTO_INCREMENT PRIMARY KEY, "
            + "user_id INT NOT NULL, "
            + "customer_name VARCHAR(100) NOT NULL, "
            + "address VARCHAR(255) NOT NULL, "
            + "contact VARCHAR(30) NOT NULL, "
            + "payment_method VARCHAR(50) NOT NULL, "
            + "total_price DECIMAL(10,2) NOT NULL, "
            + "order_status VARCHAR(50) DEFAULT 'Pending', "
            + "payment_status VARCHAR(30) DEFAULT 'Pending', "
            + "order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
            + "CONSTRAINT fk_orders_user "
            + "FOREIGN KEY (user_id) REFERENCES users(id) "
            + "ON UPDATE CASCADE ON DELETE RESTRICT"
            + ") ENGINE=InnoDB",

            "CREATE TABLE IF NOT EXISTS order_items ("
            + "item_id INT AUTO_INCREMENT PRIMARY KEY, "
            + "order_id INT NOT NULL, "
            + "product_id INT NOT NULL, "
            + "product_name VARCHAR(100) NOT NULL, "
            + "price DECIMAL(10,2) NOT NULL, "
            + "quantity INT NOT NULL, "
            + "subtotal DECIMAL(10,2) NOT NULL, "
            + "CONSTRAINT fk_items_order "
            + "FOREIGN KEY (order_id) REFERENCES orders(order_id) "
            + "ON UPDATE CASCADE ON DELETE CASCADE, "
            + "CONSTRAINT fk_items_product "
            + "FOREIGN KEY (product_id) REFERENCES products(id) "
            + "ON UPDATE CASCADE ON DELETE RESTRICT"
            + ") ENGINE=InnoDB",

            "CREATE TABLE IF NOT EXISTS product_reviews ("
            + "review_id INT AUTO_INCREMENT PRIMARY KEY, "
            + "product_id INT NOT NULL, "
            + "user_id INT NOT NULL, "
            + "stars INT NOT NULL, "
            + "comment TEXT, "
            + "review_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
            + "CONSTRAINT fk_reviews_product "
            + "FOREIGN KEY (product_id) REFERENCES products(id) "
            + "ON UPDATE CASCADE ON DELETE RESTRICT, "
            + "CONSTRAINT fk_reviews_user "
            + "FOREIGN KEY (user_id) REFERENCES users(id) "
            + "ON UPDATE CASCADE ON DELETE RESTRICT, "
            + "CHECK (stars BETWEEN 1 AND 5)"
            + ") ENGINE=InnoDB"
        };

        try (Connection conn = getConnection()) {

            if (conn == null) {
            System.out.println("Cannot create tables. Database connection failed.");
            return;
        }

        try (Statement stmt = conn.createStatement()) {

            for (String sql : tables) {
                stmt.executeUpdate(sql);
            }
            System.out.println("All database tables are ready!");
        }
    } catch (SQLException e) {
        System.out.println("Table creation failed!");
        e.printStackTrace();
    }
}

    public static void addPaymentStatusColumn() {

        String query = "ALTER TABLE orders "
                     + "ADD COLUMN payment_status VARCHAR(30) DEFAULT 'Pending'";

        try (Connection conn = getConnection()) {

            if (conn == null) {
                return;
            }

            DatabaseMetaData meta = conn.getMetaData();
            boolean columnExists = false;

            try (ResultSet result = meta.getColumns(
                    conn.getCatalog(), null, "orders", "payment_status")) {

                if (result.next()) {
                    columnExists = true;
                }
            }

            if (!columnExists) {

                try (Statement stmt = conn.createStatement()) {
                    stmt.executeUpdate(query);
                }

                System.out.println("Payment status column added!");

            } else {
                System.out.println("Payment status column already exists.");
            }

        } catch (SQLException e) {
            System.out.println("Failed to add payment status column!");
            e.printStackTrace();
        }
    }

    static void addDeliveryAddressColumn() {
        try (Connection conn = getConnection()) {
            if (conn == null) {
                return;
            }

            try (ResultSet columns = conn.getMetaData().getColumns(
                    conn.getCatalog(), null, "users", "delivery\\_address")) {
                if (columns.next()) {
                    return;
                }
            }

            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("ALTER TABLE users ADD COLUMN delivery_address VARCHAR(255)");
            } catch (SQLException ex) {
                if (!"42S21".equals(ex.getSQLState())) {
                    throw ex;
                }
            }
        } catch (SQLException ex) {
            System.out.println("Failed to add delivery address column!");
            ex.printStackTrace();
        }
    }

    public static void defaultadmin() throws Exception {

        String insert = "INSERT IGNORE INTO users(username, email, password, `role`) "
                      + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                System.out.println("Cannot create default admin. Database connection failed.");
                return;
            }

            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(CREATE_USERS_TABLE);

                try (ResultSet columns = conn.getMetaData().getColumns(
                        conn.getCatalog(), null, "users", "role")) {

                    if (!columns.next()) {
                        try {
                            stmt.executeUpdate(
                                "ALTER TABLE users ADD COLUMN `role` "
                                + "VARCHAR(20) NOT NULL DEFAULT 'User'"
                            );
                        } catch (SQLException ex) {
                            if (!"42S21".equals(ex.getSQLState())) {
                                throw ex;
                            }
                        }
                    }
                }
            }

            String password = "admin123";
            String hash = Encryption.securePassword(password);

            try (PreparedStatement ps = conn.prepareStatement(insert)) {

                ps.setString(1, "Admin");
                ps.setString(2, "admin@gmail.com");
                ps.setString(3, hash);
                ps.setString(4, "Admin");

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Default Admin is created!");
                } else {
                    System.out.println("Admin already exists.");
                }
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void initializeDatabase() {

        createDatabase();
        createTables();
        addDeliveryAddressColumn();
        addPaymentStatusColumn();

        try {
            defaultadmin();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
