package ru.itis.test;

import ru.itis.models.Product;
import ru.itis.repositories.JdbcProductRepository;
import ru.itis.repositories.JdbcReviewRepository;
import ru.itis.repositories.ProductRepository;
import ru.itis.repositories.ReviewRepository;
import ru.itis.services.ReviewService;
import ru.itis.services.ReviewServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ReviewRepository reviewRepository = new JdbcReviewRepository();
        ProductRepository productRepository = new JdbcProductRepository();

        ReviewService reviewService = new ReviewServiceImpl(reviewRepository, productRepository);

        System.out.println((int) '1');
    }
}
