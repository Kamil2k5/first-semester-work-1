package ru.itis.repositories;

import ru.itis.models.Purchase;

import java.util.List;

public interface PurchaseRepository {
    void addPurchase(String purchaseId, long userId, String prodId, int price);
    List<Purchase> getAllPurchases(int begin, int end);
    int getPurchasesCount();
}
