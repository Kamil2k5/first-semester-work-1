package ru.itis.repositories;

import ru.itis.models.Review;

import java.util.List;

public interface ReviewRepository {
    int addReview(String username, String prodId, String productName, int mark, String reviewText);
    int getReviewCount();
    void updateMark(String username, String productName, int newMark);
    void updateText(String username, String productName, String newText);
    int removeReview(String username, String productName);
    List<Review> getReviews(String productId, int begin, int end);
    List<Review> getReviewsByUsername(String username, int begin, int end);
    Review getReviewById(Long reviewId);
    Review getReviewByUsernameAndProductName(String username, String productName);
}
