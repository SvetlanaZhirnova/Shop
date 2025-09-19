package shop.service.impl;

import shop.model.Product;
import shop.repository.ProductRepository;
import shop.service.ProductService;
import shop.exception.ProductNotFoundException;
import util.Constants;

import java.util.List;
import java.util.stream.Collectors;

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Товар с ID " + id + " не найден"));
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        return productRepository.findAll().stream()
                .filter(product -> product.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                        product.getDescription().toLowerCase().contains(keyword.toLowerCase()) ||
                        product.getManufacturer().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> filterByPrice(double minPrice, double maxPrice) {
        if (minPrice < Constants.MIN_PRODUCT_PRICE || maxPrice < minPrice) {
            throw new IllegalArgumentException("Неверный диапазон цен");
        }
        return productRepository.findByPriceRange(minPrice, maxPrice);
    }

    @Override
    public List<Product> filterByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public List<Product> filterByManufacturer(String manufacturer) {
        return productRepository.findByManufacturer(manufacturer);
    }

    @Override
    public void updateProductStock(String productId, int quantity) {
        Product product = getProductById(productId);
        int newStock = product.getStock() + quantity;
        if (newStock < Constants.MIN_PRODUCT_STOCK) {
            throw new IllegalArgumentException("Недостаточный остаток на складе");
        }
        product.setStock(newStock);
        productRepository.update(product);
    }

    @Override
    public void rateProduct(String productId, String userId, int rating, String comment) {
        if (rating < Constants.MIN_RATING || rating > Constants.MAX_RATING) {
            throw new IllegalArgumentException("Рейтинг должен быть от 1 до 5");
        }

        Product product = getProductById(productId);
        // Логика расчета среднего рейтинга
        // В реальном приложении здесь была бы база данных рейтингов
        productRepository.update(product);
    }

    @Override
    public void searchProducts() {

    }
}
