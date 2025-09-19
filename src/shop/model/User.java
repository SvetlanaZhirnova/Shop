package shop.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final String id;
    private final String username;
    private final String email;
    private final List<String> orderHistory;
    private final List<String> favoriteCategories;

    public User(String id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.orderHistory = new ArrayList<>();
        this.favoriteCategories = new ArrayList<>();
    }

    // Getters
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public List<String> getOrderHistory() { return orderHistory; }
    public List<String> getFavoriteCategories() { return favoriteCategories; }

    public void addOrder(String orderId) {
        orderHistory.add(orderId);
    }

    public void addFavoriteCategory(String category) {
        if (!favoriteCategories.contains(category)) {
            favoriteCategories.add(category);
        }
    }
}