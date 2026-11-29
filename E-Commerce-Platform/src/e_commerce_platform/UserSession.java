package e_commerce_platform;

import java.util.HashMap;

public class UserSession {

    private static HashMap<String, Object> session =
            new HashMap<>();

    public static void setUser(int id, String name, String userEmail) {
        session.put("userId", id);
        session.put("username", name);
        session.put("email", userEmail);
import e_commerce_platform.ui.userProfilePage;

public class UserSession {
    
    private static int userId;
    private static String username;
    private static String email;
    private static String role;
    
    public static void setUser(int id, String name, String userEmail, String role) {
        userId = id;
        username = name;
        email = userEmail;
        role = role;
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

    public static void clearSession() {
        session.clear();
    public static String getRole() {
        return role;
    }
    public static boolean isAdmin() {
        return role != null && role.equalsIgnoreCase("ADMIN");
    }
    public static void clearSession() {
        userId = 0;
        username = null;
        email = null;
        role = null;
    }
}
