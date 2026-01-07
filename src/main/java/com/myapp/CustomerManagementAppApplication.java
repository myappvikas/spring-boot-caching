package com.myapp;

import com.myapp.enties.Customer;
import com.myapp.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CustomerManagementAppApplication implements CommandLineRunner {

	@Autowired
	private CustomerService customerService;

	public static void main(String[] args) {
		SpringApplication.run(CustomerManagementAppApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Customer customer = new Customer();
		customer.setName("vikas");
		customer.setAddress("mumbai");

		Customer savedcustomer = customerService.saveCustomer(customer);
		System.out.println(customer);

	}
}
