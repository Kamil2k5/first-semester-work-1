package ru.itis.repositories;

import ru.itis.models.Product;

import java.util.List;

public interface ProductRepository {
    void addProduct(String productId, String name, char gender, char age, String product_size, String category,
                    int price, int inStockCount, int ratingCount, int ratingSum, String picRef);
    void updatePositionPrice(String productId, int newPrice);
    void updatePositionInStockCount(String productId, int newCount);
    void updateRating(String name, int newRate, boolean isAdded);
    void removeProduct(String name);
    void renameProduct(String name, String newName);
    List<Product> getAllProds(int begin, int end);
    List<Product> getProductsBySpecs(String name, Character gender, Character age,
         String product_size, String category, int begin, int end);
    Product getProdById(String id);
    int getProdCnt();
}
