package com.bankingsystem.model;

import java.util.Date;
import java.util.Calendar;

public class Individual extends Customer {

    // Attributes from the UML diagram
    private Date dateOfBirth;
    private String gender;
    private String occupation;
    private String customerSurname;

    // Constructor
    public Individual(String address,
                      String customerID,
                      String contactNumber,
                      String customerName,
                      Date dateOfBirth,
                      String gender,
                      String occupation,
                      String customerSurname) {

        super(address, customerID, contactNumber, customerName);

        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.occupation = occupation;
        this.customerSurname = customerSurname;
    }

    // Calculate customer's age
    public int getAge() {

        Calendar today = Calendar.getInstance();
        Calendar birthDate = Calendar.getInstance();

        birthDate.setTime(dateOfBirth);

        int age = today.get(Calendar.YEAR)
                - birthDate.get(Calendar.YEAR);

        if (today.get(Calendar.DAY_OF_YEAR)
                < birthDate.get(Calendar.DAY_OF_YEAR)) {
            age--;
        }

        return age;
    }

    // Verify customer ID
    public boolean verifyCustomerID() {

        return getCustomerID() != null
                && !getCustomerID().trim().isEmpty();
    }

    // Check employment status
    public boolean checkEmploymentStatus() {

        return occupation != null
                && !occupation.trim().isEmpty();
    }

    // Getters
    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getCustomerSurname() {
        return customerSurname;
    }
}