package shop.service;

import shop.model.User;
import java.util.Optional;

public interface UserService {
    User registerUser(String username, String email);
    Optional<User> getUserById(String id);
    Optional<User> getUserByUsername(String username);
    void addToOrderHistory(String userId, String orderId);
    void addFavoriteCategory(String userId, String category);
}