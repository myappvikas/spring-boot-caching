package com.myapp.service;

import com.myapp.enties.Customer;

import java.util.Optional;

public interface CustomerService {

    Customer saveCustomer(Customer customer);
    Optional<Customer> getCustomerById(int customerId);
}
