package ru.itis.models;

public class Purchase {

    private String purchaseId;
    private long userId;
    private String productId;
    private int price;

    public Purchase(String purchaseId, long userId, String productId, int price) {
        this.purchaseId = purchaseId;
        this.userId = userId;
        this.productId = productId;
        this.price = price;
    }

    public String getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(String purchaseId) {
        this.purchaseId = purchaseId;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
