package com.bankingsystem.controller;

import com.bankingsystem.dao.CustomerRepository;
import com.bankingsystem.model.Customer;

public class LoginController {

    private CustomerRepository customerRepository;

    public LoginController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public boolean verifyCustomerID(String customerID) {
        Customer customer = customerRepository.findCustomerByID(customerID);
        return customer != null;
    }

    public boolean login(String customerID) {
        return verifyCustomerID(customerID);
    }

    public Customer getLoggedInCustomer(String customerID) {
    return customerRepository.findCustomerByID(customerID);
}
public CustomerRepository getCustomerRepository() {
    return customerRepository;
}
}