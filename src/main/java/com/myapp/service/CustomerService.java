package com.myapp.service;

import com.myapp.enties.Customer;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;

public interface CustomerService {

    // CREATE → Update cache
    @CachePut(value = "customers", key = "#result.id")
    Customer createCustomer(Customer product);

    // READ by ID → Cache result
    @Cacheable(value = "customers", key = "#id")
    Customer getCustomerById(Long id);

    // READ all → No cache (can be large)
    List<Customer> getAllCustomers();

    // UPDATE → Update cache
    @CachePut(value = "customers", key = "#id")
    Customer updateCustomer(Long id, Customer updated);

    // DELETE → Evict cache
    @CacheEvict(value = "customers", key = "#id")
    void deleteCustomer(Long id);
}
