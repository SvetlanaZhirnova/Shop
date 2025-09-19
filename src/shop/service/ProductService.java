package shop.service;

import shop.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(String id);
    List<Product> searchProducts(String keyword);
    List<Product> filterByPrice(double minPrice, double maxPrice);
    List<Product> filterByCategory(String category);
    List<Product> filterByManufacturer(String manufacturer);
    void updateProductStock(String productId, int quantity);
    void rateProduct(String productId, String userId, int rating, String comment);

    void searchProducts();
}