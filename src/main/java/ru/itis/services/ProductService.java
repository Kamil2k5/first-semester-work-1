package ru.itis.services;

import ru.itis.models.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProds(int begin, int end);
    List<Product> getProductsBySpecs(String name, Character gender, Character age,
         String product_size, String category, int begin, int end);
    Product getProdById(String id);
    int getProdCnt();
    void addProd(String name, char gender, char age, String product_size, String category,
             int price, int inStockCount, int ratingCount, int ratingSum, String picRef);
    void updatePositionPrice(String name, int newPrice);
    void updatePositionInStockCount(String name, int newCount);
}
