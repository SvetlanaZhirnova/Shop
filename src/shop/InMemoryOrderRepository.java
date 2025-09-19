package shop;

import shop.model.Order;
import shop.repository.OrderRepository;

import java.util.List;
import java.util.Optional;

public class InMemoryOrderRepository implements OrderRepository {
    @Override
    public List<Order> findAll() {
        return List.of();
    }

    @Override
    public Optional<Order> findById(String id) {
        return Optional.empty();
    }

    @Override
    public List<Order> findByUserId(String userId) {
        return List.of();
    }

    @Override
    public void save(Order order) {

    }

    @Override
    public void update(Order order) {

    }
}
