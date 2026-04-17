package com.ecommerce.salessystem.controller;

import com.ecommerce.salessystem.dto.ProductDTO;
import com.ecommerce.salessystem.model.Product;
import com.ecommerce.salessystem.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping
    public Product create(@RequestBody ProductDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<Product> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable String id,
                          @RequestBody ProductDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @PutMapping("/discount")
    public void applyDiscount(@RequestParam String type,
                              @RequestParam double discount) {
        service.applyDiscountByType(type, discount);
    }
}
