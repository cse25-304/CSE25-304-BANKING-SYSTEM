package com.bankingsystem.model;

public abstract class Account {

    // Attributes from the UML diagram
    private String accountNumber;
    private double accountBalance;
    private String branch;
    private String customerID;
    private String customerName;
    private Customer customer;

    // Constructor
    public Account(String accountNumber,
                   double accountBalance,
                   String branch) {

        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        this.branch = branch;
    }

    // Deposit money
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be greater than zero."
            );
        }

        accountBalance += amount;
    }

    // Withdraw money
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > accountBalance) {
            throw new IllegalArgumentException(
                "Insufficient account balance."
            );
        }

        accountBalance -= amount;
    }

    // Get account balance
    public double getBalance() {
        return accountBalance;
    }

    // Calculate monthly interest
    public double calculateMonthlyInterest() {
        return 0.0;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getBranch() {
        return branch;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Customer getCustomer() {
        return customer;
    }

    // Setters
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}