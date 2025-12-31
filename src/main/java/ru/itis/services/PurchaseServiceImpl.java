package ru.itis.services;

import ru.itis.models.Purchase;
import ru.itis.repositories.PurchaseRepository;

import java.util.List;
import java.util.UUID;

public class PurchaseServiceImpl implements PurchaseService{

    private PurchaseRepository purchaseRepository;

    public PurchaseServiceImpl(PurchaseRepository purchaseRepository) {
        this.purchaseRepository = purchaseRepository;
    }

    @Override
    public void addPurchase(long userId, String prodId, int price) {
        purchaseRepository.addPurchase(UUID.randomUUID().toString(), userId, prodId, price);
    }

    @Override
    public List<Purchase> getAllPurchases(int begin, int end) {
        return purchaseRepository.getAllPurchases(begin, end);
    }

    @Override
    public int getPurchasesCount(){
        return purchaseRepository.getPurchasesCount();
    }
}
