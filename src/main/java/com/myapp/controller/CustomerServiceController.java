package com.myapp.controller;

import com.myapp.enties.Customer;
import com.myapp.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/myapp")
public class CustomerServiceController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/save")
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer){
        Customer savedCustomer = customerService.saveCustomer(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<Customer> getCustomer(@PathVariable int customerId){
        Optional<Customer> customer = customerService.getCustomerById(customerId);
        Customer customerInfo = null;
        if(customer.isPresent()){
            customerInfo = customer.get();
        }
        return new ResponseEntity<>(customerInfo,HttpStatus.OK);
    }
}
