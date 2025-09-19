package shop.filter;

import shop.model.Product;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ProductFilter {
    public static List<Product> filterProducts(List<Product> products, Predicate<Product> predicate) {
        return products.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    public static Predicate<Product> byKeyword(String keyword) {
        return product -> product.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                product.getDescription().toLowerCase().contains(keyword.toLowerCase());
    }

    public static Predicate<Product> byPriceRange(double min, double max) {
        return product -> product.getPrice() >= min && product.getPrice() <= max;
    }

    public static Predicate<Product> byCategory(String category) {
        return product -> product.getCategory().name().equalsIgnoreCase(category);
    }

    public static Predicate<Product> byManufacturer(String manufacturer) {
        return product -> product.getManufacturer().equalsIgnoreCase(manufacturer);
    }
}
