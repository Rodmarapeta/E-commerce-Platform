package e_commerce_platform;

import java.util.ArrayList;

public class User {
    private int id;
    private String name;
    private String email;
    private ArrayList<Order> orderHistory;
    
    public User(int userId, String userName, String userEmail) {
        id = userId;
        name = userName;
        email = userEmail;
        orderHistory = new ArrayList<>();
    }
    
    public int getId() {
    return id;
    }

    public String getName() {
    return name;
    }

    public String getEmail() {
    return email;
    }

    public ArrayList<Order> getOrderHistory() {
    return orderHistory;
    }

    public void addOrder(Order order) {
        if (order != null) {
        orderHistory.add(order);
        
    }
  }
}
