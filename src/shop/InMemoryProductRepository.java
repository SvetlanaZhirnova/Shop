package shop;

import shop.model.Product;
import shop.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

public class InMemoryProductRepository implements ProductRepository {
    @Override
    public List<Product> findAll() {
        return List.of();
    }

    @Override
    public Optional<Product> findById(String id) {
        return Optional.empty();
    }

    @Override
    public List<Product> findByCategory(String category) {
        return List.of();
    }

    @Override
    public List<Product> findByManufacturer(String manufacturer) {
        return List.of();
    }

    @Override
    public List<Product> findByPriceRange(double minPrice, double maxPrice) {
        return List.of();
    }

    @Override
    public void save(Product product) {

    }

    @Override
    public void update(Product product) {

    }
}
