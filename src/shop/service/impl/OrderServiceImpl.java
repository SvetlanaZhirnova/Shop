package shop.service.impl;

import shop.model.Order;
import shop.model.OrderStatus;
import shop.repository.OrderRepository;
import shop.service.OrderService;
import shop.service.ProductService;
import shop.exception.OrderNotFoundException;
import shop.exception.InsufficientStockException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final ProductService productService;

    public OrderServiceImpl(OrderRepository orderRepository, ProductService productService) {
        this.orderRepository = orderRepository;
        this.productService = productService;
    }

    @Override
    public Order createOrder(String userId, Map<String, Integer> products) {
        double totalAmount = 0;
        Map<String, Integer> validatedProducts = new HashMap<>();

        // Проверка наличия товаров и расчет суммы
        for (Map.Entry<String, Integer> entry : products.entrySet()) {
            String productId = entry.getKey();
            int quantity = entry.getValue();

            var product = productService.getProductById(productId);
            if (product.getStock() < quantity) {
                throw new InsufficientStockException("Недостаточно товара: " + product.getName());
            }

            totalAmount += product.getPrice() * quantity;
            validatedProducts.put(productId, quantity);
        }

        // Создание заказа
        Order order = new Order(generateOrderId(), userId, validatedProducts, totalAmount);
        orderRepository.save(order);

        // Обновление остатков
        for (Map.Entry<String, Integer> entry : validatedProducts.entrySet()) {
            productService.updateProductStock(entry.getKey(), -entry.getValue());
        }

        return order;
    }

    @Override
    public Order getOrderById(String id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Заказ с ID " + id + " не найден"));
    }

    @Override
    public List<Order> getUserOrders(String userId) {
        return orderRepository.findByUserId(userId);
    }

    @Override
    public void updateOrderStatus(String orderId, String status) {
        Order order = getOrderById(orderId);
        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        orderRepository.update(order);
    }

    @Override
    public void cancelOrder(String orderId) {
        Order order = getOrderById(orderId);
        if (order.getStatus() == OrderStatus.PROCESSING) {
            order.setStatus(OrderStatus.CANCELLED);

            // Возврат товаров на склад
            for (Map.Entry<String, Integer> entry : order.getProducts().entrySet()) {
                productService.updateProductStock(entry.getKey(), entry.getValue());
            }

            orderRepository.update(order);
        }
    }

    @Override
    public void returnOrder(String orderId) {
        Order order = getOrderById(orderId);
        if (order.getStatus() == OrderStatus.DELIVERED) {
            order.setStatus(OrderStatus.RETURNED);

            // Возврат товаров на склад
            for (Map.Entry<String, Integer> entry : order.getProducts().entrySet()) {
                productService.updateProductStock(entry.getKey(), entry.getValue());
            }

            orderRepository.update(order);
        }
    }

    @Override
    public void repeatOrder(String orderId) {
        Order originalOrder = getOrderById(orderId);
        createOrder(originalOrder.getUserId(), originalOrder.getProducts());
    }

    private String generateOrderId() {
        return "ORD" + System.currentTimeMillis();
    }
}
