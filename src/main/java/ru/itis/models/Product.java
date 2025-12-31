package ru.itis.models;

import java.io.File;

public class Product {
    private String productId;
    private String name;
    private char gender;
    private char age;
    private String size;
    private String category;
    private int price;
    private int inStockCount;
    private int ratingCount;
    private int ratingSum;
    private String picRef;

    public Product(String productId, String name, char gender, char age, String size,
       String category, int price, int inStockCount, int ratingCount, int ratingSum, String picRef){
        this.productId = productId;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.size = size;
        this.category = category;
        this.price = price;
        this.inStockCount = inStockCount;
        this.ratingCount = ratingCount;
        this.ratingSum = ratingSum;
        this.picRef = picRef;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getInStockCount() {
        return inStockCount;
    }

    public void setInStockCount(int inStockCount) {
        this.inStockCount = inStockCount;
    }

    public int getRatingCount() {
        return ratingCount;
    }

    public void setRatingCount(int ratingCount) {
        this.ratingCount = ratingCount;
    }

    public int getRatingSum() {
        return ratingSum;
    }

    public void setRatingSum(int ratingSum) {
        this.ratingSum = ratingSum;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public char getAge() {
        return age;
    }

    public void setAge(char age) {
        this.age = age;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPicRef() {
        return picRef;
    }

    public void setPicRef(String picRef) {
        this.picRef = picRef;
    }

}
