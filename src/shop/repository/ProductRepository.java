package shop.repository;

import shop.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> findAll();
    Optional<Product> findById(String id);
    List<Product> findByCategory(String category);
    List<Product> findByManufacturer(String manufacturer);
    List<Product> findByPriceRange(double minPrice, double maxPrice);
    void save(Product product);
    void update(Product product);
}
