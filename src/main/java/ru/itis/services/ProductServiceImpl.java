package ru.itis.services;

import ru.itis.models.Product;
import ru.itis.repositories.ProductRepository;

import java.util.List;
import java.util.UUID;

public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private int prodCnt;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
        prodCnt = productRepository.getProdCnt();
    }

    @Override
    public List<Product> getAllProds(int begin, int end) {
        return productRepository.getAllProds(begin, end);
    }

    @Override
    public List<Product> getProductsBySpecs(String name, Character gender, Character age,
        String product_size, String category, int begin, int end) {
        return productRepository.getProductsBySpecs(name, gender, age, product_size, category,
            begin, end);
    }

    @Override
    public Product getProdById(String id) {
        return productRepository.getProdById(id);
    }

    @Override
    public int getProdCnt(){
        return prodCnt;
    }

    @Override
    public void addProd(String name, char gender, char age, String product_size,
                String category, int price, int inStockCount, int ratingCount, int ratingSum, String picRef) {
        String productId = UUID.randomUUID().toString();
        productRepository.addProduct(productId, name, gender, age, product_size, category, price, inStockCount,
                ratingCount, ratingSum, picRef);
    }

    @Override
    public void updatePositionPrice(String productId, int newPrice) {
        productRepository.updatePositionPrice(productId, newPrice);
    }

    @Override
    public void updatePositionInStockCount(String productId, int newCount) {
        productRepository.updatePositionInStockCount(productId, newCount);
    }
}
