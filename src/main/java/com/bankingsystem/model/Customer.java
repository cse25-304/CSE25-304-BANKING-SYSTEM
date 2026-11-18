package com.bankingsystem.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Customer {

    // Attributes from the UML diagram
    private String address;
    private String customerID;
    private List<Account> accounts;
    private String contactNumber;
    private String customerName;

    // Constructor
    public Customer(String address, String customerID,
                    String contactNumber, String customerName) {

        this.address = address;
        this.customerID = customerID;
        this.contactNumber = contactNumber;
        this.customerName = customerName;
        this.accounts = new ArrayList<>();
    }

    // Open an account
    public void openAccount(Account account) {

    if (account == null) {
        throw new IllegalArgumentException("Account cannot be null.");
    }

    if (account instanceof ChequeAccount) {

        if (!(this instanceof Individual)) {
            throw new IllegalArgumentException(
                "Only individual customers can open cheque accounts."
            );
        }

        Individual individual = (Individual) this;

        if (!individual.checkEmploymentStatus()) {
            throw new IllegalArgumentException(
                "Customer must be employed to open a cheque account."
            );
        }
    }

    account.setCustomer(this);
    account.setCustomerID(customerID);
    account.setCustomerName(customerName);

    accounts.add(account);
}


    // Get all customer accounts
    public List<Account> getAccount() {
        return new ArrayList<>(accounts);
    }

    // Login
    public boolean login() {
        return true;
    }

    // Logout
    public void logout() {
        System.out.println(customerName + " has logged out.");
    }

    // Getters
    public String getAddress() {
        return address;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getCustomerName() {
        return customerName;
    }
}