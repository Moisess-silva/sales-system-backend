package com.ecommerce.salessystem.controller;

import com.ecommerce.salessystem.dto.PurchaseDTO;
import com.ecommerce.salessystem.model.Purchase;
import com.ecommerce.salessystem.service.PurchaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchases")
@RequiredArgsConstructor
public class PurchaseController {

    private final PurchaseService service;

    @PostMapping
    public Purchase create(@RequestBody PurchaseDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<Purchase> findAll() {
        return service.findAll();
    }
}