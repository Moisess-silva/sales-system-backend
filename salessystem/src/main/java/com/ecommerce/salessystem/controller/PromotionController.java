package com.ecommerce.salessystem.controller;

import com.ecommerce.salessystem.dto.PromotionDTO;
import com.ecommerce.salessystem.model.Promotion;
import com.ecommerce.salessystem.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/promotions")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService service;

    @PostMapping
    public Promotion create(@RequestBody PromotionDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<Promotion> findAll() {
        return service.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<Promotion> getByUser(@PathVariable String userId) {
        return service.getPromotionsForUser(userId);
    }
}