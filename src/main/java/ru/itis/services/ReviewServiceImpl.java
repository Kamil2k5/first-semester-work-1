package ru.itis.services;

import ru.itis.models.Review;
import ru.itis.repositories.ProductRepository;
import ru.itis.repositories.ReviewRepository;

import java.util.ArrayList;
import java.util.List;

public class ReviewServiceImpl implements ReviewService{

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, ProductRepository productRepository){
        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
    }

    @Override
    public List<Review> getReviews(String productId, int begin, int end){
        return reviewRepository.getReviews(productId, begin, end);
    }

    @Override
    public List<Review> getReviewsByUsername(String username, int begin, int end) {
        return reviewRepository.getReviewsByUsername(username, begin, end);
    }

    @Override
    public int addReview(String username, String prodId, int mark, String text) {
        String productName = productRepository.getProdById(prodId).getName();
        int a = reviewRepository.addReview(username, prodId, productName, mark, text);
        if (a == 0) {
            productRepository.updateRating(productName, mark, true);
        }
        return a;
    }

    @Override
    public void removeReview(String username, String productName) {
        int tempMark = reviewRepository.removeReview(username, productName);
        productRepository.updateRating(productName, tempMark, false);
    }

    @Override
    public void updateReviewMark(String username, String productName, int newMark) {
        Review review = reviewRepository.getReviewByUsernameAndProductName(username, productName);
        productRepository.updateRating(productName, review.getMark(), false);
        reviewRepository.updateMark(username, productName, newMark);
        productRepository.updateRating(productName, newMark, true);
    }

    @Override
    public void updateReviewText(String username, String productName, String newText) {
        reviewRepository.updateText(username, productName, newText);
    }

    @Override
    public int getReviewCount() {
        return reviewRepository.getReviewCount();
    }

    @Override
    public Review getReviewById(Long reviewId){
        return reviewRepository.getReviewById(reviewId);
    }
}
