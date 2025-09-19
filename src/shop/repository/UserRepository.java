package shop.repository;

import shop.model.User;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(String id);
    Optional<User> findByUsername(String username);
    void save(User user);
    void update(User user);
}