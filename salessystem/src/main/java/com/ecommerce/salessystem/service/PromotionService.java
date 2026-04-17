package com.ecommerce.salessystem.service;

import com.ecommerce.salessystem.dto.PromotionDTO;
import com.ecommerce.salessystem.model.Promotion;
import com.ecommerce.salessystem.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PromotionService {

    private final PromotionRepository repository;

    public Promotion create(PromotionDTO dto) {
        Promotion promotion = new Promotion();

        promotion.setProductId(dto.getProductId());
        promotion.setDescription(dto.getDescription());
        promotion.setDiscount(dto.getDiscount());
        promotion.setTargetUserIds(dto.getTargetUserIds());

        return repository.save(promotion);
    }

    public List<Promotion> findAll() {
        return repository.findAll();
    }

    public List<Promotion> getPromotionsForUser(String userId) {
        return repository.findAll()
                .stream()
                .filter(p -> p.getTargetUserIds().contains(userId))
                .toList();
    }
}