package shop.repository;

import shop.model.Order;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    List<Order> findAll();
    Optional<Order> findById(String id);
    List<Order> findByUserId(String userId);
    void save(Order order);
    void update(Order order);
}