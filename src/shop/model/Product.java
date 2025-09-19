package shop.model;

public class Product {
    private final String id;
    private final String name;
    private final String description;
    private final double price;
    private final String manufacturer;
    private final Category category;
    private int stock;
    private double averageRating;

    public Product(String id, String name, String description, double price,
                   String manufacturer, Category category, int stock) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.manufacturer = manufacturer;
        this.category = category;
        this.stock = stock;
        this.averageRating = 0.0;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getManufacturer() { return manufacturer; }
    public Category getCategory() { return category; }
    public int getStock() { return stock; }
    public double getAverageRating() { return averageRating; }

    public void setStock(int stock) { this.stock = stock; }
    public void setAverageRating(double averageRating) { this.averageRating = averageRating; }

    @Override
    public String toString() {
        return String.format("%s - %s (%.2f руб.) [В наличии: %d, Рейтинг: %.1f]",
                name, manufacturer, price, stock, averageRating);
    }
}