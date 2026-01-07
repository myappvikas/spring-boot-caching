package com.myapp.service;

import com.myapp.enties.Customer;

import java.util.Optional;

public interface CustomerService {
    public Customer saveCustomer(Customer customer);

    public Optional<Customer> getCustomerById(int customerId);
}
