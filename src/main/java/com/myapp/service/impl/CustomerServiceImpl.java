package com.myapp.service.impl;

import com.myapp.enties.Customer;
import com.myapp.repository.CustomerServiceRepository;
import com.myapp.service.CustomerService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerServiceRepository repository;

    public CustomerServiceImpl(CustomerServiceRepository repository) {
        this.repository = repository;
    }

    // CREATE → Update cache
    @Override
    public Customer createCustomer(Customer customer) {
        return repository.save(customer);
    }

    // READ by ID → Cache result
    @Override
    public Customer getCustomerById(Long id) {
        simulateSlowService();
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // READ all → No cache (can be large)
    @Override
    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    // UPDATE → Update cache
    @Override
    public Customer updateCustomer(Long id, Customer updated) {
        Customer existing = getCustomerById(id);
        existing.setName(updated.getName());
        existing.setAddress(updated.getAddress());
        return repository.save(existing);
    }

    // DELETE → Evict cache
    @Override
    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }

    private void simulateSlowService() {
        try {
            Thread.sleep(3000); // to show cache effect
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}