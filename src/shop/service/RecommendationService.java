package shop.service;

import shop.model.Product;
import java.util.List;

public interface RecommendationService {
    List<Product> getRecommendationsForUser(String userId);
    List<Product> getSimilarProducts(String productId);
}