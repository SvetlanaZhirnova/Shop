package shop;

import shop.model.User;
import shop.repository.UserRepository;

import java.util.Optional;

public class InMemoryUserRepository implements UserRepository {
    @Override
    public Optional<User> findById(String id) {
        return Optional.empty();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return Optional.empty();
    }

    @Override
    public void save(User user) {

    }

    @Override
    public void update(User user) {

    }
}
