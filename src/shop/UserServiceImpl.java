package shop;

import shop.model.User;
import shop.repository.UserRepository;
import shop.service.UserService;

import java.util.Optional;

public class UserServiceImpl implements UserService {
    public UserServiceImpl(UserRepository userRepository) {
    }

    @Override
    public User registerUser(String username, String email) {
        return null;
    }

    @Override
    public Optional<User> getUserById(String id) {
        return Optional.empty();
    }

    @Override
    public Optional<User> getUserByUsername(String username) {
        return Optional.empty();
    }

    @Override
    public void addToOrderHistory(String userId, String orderId) {

    }

    @Override
    public void addFavoriteCategory(String userId, String category) {

    }
}
