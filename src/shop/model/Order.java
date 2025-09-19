package shop.model;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Order {
    private final String id;
    private final String userId;
    private final Map<String, Integer> products;
    private final double totalAmount;
    private final LocalDateTime orderDate;
    private OrderStatus status;
    private String trackingNumber;

    public Order(String id, String userId, Map<String, Integer> products, double totalAmount) {
        this.id = id;
        this.userId = userId;
        this.products = new HashMap<>(products);
        this.totalAmount = totalAmount;
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.PROCESSING;
        this.trackingNumber = "";
    }

    // Getters
    public String getId() { return id; }
    public String getUserId() { return userId; }
    public Map<String, Integer> getProducts() { return products; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public OrderStatus getStatus() { return status; }
    public String getTrackingNumber() { return trackingNumber; }

    public void setStatus(OrderStatus status) { this.status = status; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
}
