package com.ecommerce.salessystem.repository;

import com.ecommerce.salessystem.model.Purchase;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseRepository extends MongoRepository<Purchase, String> {

    List<Purchase> findByCustomerId(String customerId);

}