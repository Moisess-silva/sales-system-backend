package com.ecommerce.salessystem.repository;

import com.ecommerce.salessystem.model.Customer;
import com.ecommerce.salessystem.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends MongoRepository<Customer, String> {

}