package com.ecommerce.salessystem.controller;

import com.ecommerce.salessystem.dto.CustomerDTO;
import com.ecommerce.salessystem.model.Customer;
import com.ecommerce.salessystem.model.Promotion;
import com.ecommerce.salessystem.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @PostMapping
    public Customer create(@RequestBody CustomerDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<Customer> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}/promotions")
    public List<Promotion> getPromotions(@PathVariable String id) {
        return service.getPersonalizedPromotions(id);
    }

}
