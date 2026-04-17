package com.ecommerce.salessystem.service;

import com.ecommerce.salessystem.dto.CustomerDTO;
import com.ecommerce.salessystem.model.Customer;
import com.ecommerce.salessystem.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;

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
