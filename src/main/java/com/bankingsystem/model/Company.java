package com.bankingsystem.model;

public class Company extends Customer {

    // Attributes from the UML diagram
    private String taxID;
    private String registrationNumber;

    // Constructor
    public Company(String address,
                   String customerID,
                   String contactNumber,
                   String customerName,
                   String taxID,
                   String registrationNumber) {

        super(address, customerID, contactNumber, customerName);

        this.taxID = taxID;
        this.registrationNumber = registrationNumber;
    }

    // Get company details
    public String getCompanyDetails() {

        return "Company Name: " + getCustomerName()
                + "\nTax ID: " + taxID
                + "\nRegistration Number: " + registrationNumber
                + "\nAddress: " + getAddress();
    }

    // Getters
    public String getTaxID() {
        return taxID;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }
}