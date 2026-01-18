package com.myapp.service.impl;

import com.myapp.enties.Customer;
import com.myapp.repository.CustomerServiceRepository;
import com.myapp.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerServiceRepository customerServiceRepository;

    public CustomerServiceImpl(@Autowired CustomerServiceRepository customerServiceRepository) {
        this.customerServiceRepository = customerServiceRepository;
    }

    @Override
    public Customer saveCustomer(Customer customer) {
        return customerServiceRepository.save(customer);
    }

    @Override
    @Cacheable(value = "customers", key = "#customerId")
    public Optional<Customer> getCustomerById(int customerId) {
        return customerServiceRepository.findById(customerId);
    }
}
