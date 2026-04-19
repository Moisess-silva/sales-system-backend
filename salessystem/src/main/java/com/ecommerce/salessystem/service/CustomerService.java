package com.ecommerce.salessystem.service;

import com.ecommerce.salessystem.dto.CustomerDTO;
import com.ecommerce.salessystem.model.Customer;
import com.ecommerce.salessystem.model.Promotion;
import com.ecommerce.salessystem.model.Purchase;
import com.ecommerce.salessystem.repository.CustomerRepository;
import com.ecommerce.salessystem.repository.PromotionRepository;
import com.ecommerce.salessystem.repository.PurchaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;
    private final PurchaseRepository purchaseRepository;
    private final PromotionRepository promotionRepository;

    public List<Promotion> getPersonalizedPromotions(String customerId) {

        List<Purchase> purchases = purchaseRepository.findByCustomerId(customerId);

        if (purchases.isEmpty()) {
            return List.of();
        }

        Map<String, Integer> countByType = new HashMap<>();

        for (Purchase p : purchases) {
            String type = p.getType();

            countByType.put(
                    type,
                    countByType.getOrDefault(type, 0) + 1
            );
        }

        String mostBoughtType = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : countByType.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                mostBoughtType = entry.getKey();
            }
        }

        return promotionRepository.findByType(mostBoughtType); // 🔥 retorno final
    }

    public Customer create(CustomerDTO dto) {
        Customer customer = new Customer();

        customer.setName(dto.getName());
        customer.setCpf(dto.getCpf());
        customer.setAge(dto.getAge());

        return repository.save(customer);
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }
}


