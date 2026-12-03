package e_commerce_platform;

import java.util.HashMap;

public class UserSession {

    private static HashMap<String, Object> session = new HashMap<>();
    private static Cart cart = new Cart();

    public static void setUser(int id, String name, String userEmail, String role) {
        session.put("userId", id);
        session.put("username", name);
        session.put("email", userEmail);
        session.put("role", role);
    }

    public static void setUser(int id, String name, String userEmail) {
        setUser(id, name, userEmail, "User");
    }

    public static int getUserId() {
        return (int) session.getOrDefault("userId", 0);
    }

    public static String getUsername() {
        return (String) session.get("username");
    }

    public static String getEmail() {
        return (String) session.get("email");
    }

    public static String getRole() {
        return (String) session.get("role");
    }

    public static boolean isAdmin() {
        String role = getRole();
        return role != null && role.trim().equalsIgnoreCase("ADMIN");
    }

    public static boolean isLoggedIn() {
        return getUserId() > 0;
    }

    public static Cart getCart() {
        return cart;
    }
    
    public static void setDeliveryAddress(String address) {
        session.put("deliveryAddress", address != null ? address.trim() : "");
    }

    public static String getDeliveryAddress() {
        Object addr = session.get("deliveryAddress");
        return addr != null ? addr.toString() : "";
    }

    public static void clearSession() {
        session.clear();
        cart.clearCart();
        cart = new Cart();
    }
}