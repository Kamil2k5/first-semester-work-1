package ru.itis.services;

import ru.itis.models.Review;

import java.util.List;

public interface ReviewService {
    List<Review> getReviews(String productId, int begin, int end);
    List<Review> getReviewsByUsername(String username, int begin, int end);
    int addReview(String username, String productName, int mark, String text);
    int getReviewCount();
    void removeReview(String username, String productName);
    void updateReviewMark(String username, String productName, int newMark);
    void updateReviewText(String username, String productName, String newText);
    Review getReviewById(Long reviewId);
}