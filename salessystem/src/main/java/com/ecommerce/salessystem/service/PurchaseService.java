package com.ecommerce.salessystem.service;

import com.ecommerce.salessystem.dto.PurchaseDTO;
import com.ecommerce.salessystem.model.Purchase;
import com.ecommerce.salessystem.repository.PurchaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseService {

    private final PurchaseRepository repository;

    public Purchase create(PurchaseDTO dto) {
        Purchase purchase = new Purchase();

        purchase.setProductName(dto.getProductName());
        purchase.setPrice(dto.getPrice());
        purchase.setPurchaseDate(dto.getPurchaseDate());
        purchase.setCustomerId(dto.getCustomerId());

        return repository.save(purchase);
    }

    public List<Purchase> findAll() {
        return repository.findAll();
    }
}