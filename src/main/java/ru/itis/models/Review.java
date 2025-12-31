package ru.itis.models;

public class Review {
    private Long reviewId;
    private String productName;
    private String productId;
    private int mark;
    private String reviewText;
    private String userName;

    public Review(Long reviewId, String productName, String productId, int mark, String reviewText, String userName) {
        this.reviewId = reviewId;
        this.productName = productName;
        this.productId = productId;
        this.mark = mark;
        this.reviewText = reviewText;
        this.userName = userName;
    }

    public Long getReviewId() {
        return reviewId;
    }

    public void setReviewId(Long reviewId) {
        this.reviewId = reviewId;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
