package ru.itis.services;

import ru.itis.models.Purchase;

import java.util.List;

public interface PurchaseService {
    void addPurchase(long userId, String prodId, int price);
    List<Purchase> getAllPurchases(int begin, int end);
    int getPurchasesCount();
}
