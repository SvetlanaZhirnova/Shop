package shop.service;

import shop.model.Order;
import java.util.List;
import java.util.Map;

public interface OrderService {
    Order createOrder(String userId, Map<String, Integer> products);
    Order getOrderById(String id);
    List<Order> getUserOrders(String userId);
    void updateOrderStatus(String orderId, String status);
    void cancelOrder(String orderId);
    void returnOrder(String orderId);
    void repeatOrder(String orderId);
}