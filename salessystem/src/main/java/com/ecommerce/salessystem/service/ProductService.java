package com.ecommerce.salessystem.service;

import com.ecommerce.salessystem.dto.DiscountDTO;
import com.ecommerce.salessystem.dto.ProductDTO;
import com.ecommerce.salessystem.model.Product;
import com.ecommerce.salessystem.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public Product create(ProductDTO dto) {
        Product product = new Product();

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setPromotionalPrice(dto.getPromotionalPrice());
        product.setType(dto.getType());
        product.setDescription(dto.getDescription());
        product.setExpirationDate(dto.getExpirationDate());

        return repository.save(product);
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product update(String id, ProductDTO dto) {
        Product product = findById(id);

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setPromotionalPrice(dto.getPromotionalPrice());
        product.setType(dto.getType());
        product.setDescription(dto.getDescription());
        product.setExpirationDate(dto.getExpirationDate());

        return repository.save(product);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }

    public void applyDiscountByType(String type, double discount) {
        List<Product> products = repository.findByType(type);

        for (Product product : products) {
            product.setPromotionalPrice(product.getPrice() - discount);
        }

        repository.saveAll(products);
    }
    public List<Product> applyDiscount(DiscountDTO dto) {

        System.out.println("TYPE: " + dto.getType());
        System.out.println("DISCOUNT: " + dto.getDiscount());

        List<Product> products = repository.findByType(dto.getType());

        System.out.println("PRODUCTS: " + products);

        for (Product product : products) {
            double newPrice = product.getPrice() * (1 - dto.getDiscount());
            product.setPromotionalPrice(newPrice);
        }

        return repository.saveAll(products);
    }
}