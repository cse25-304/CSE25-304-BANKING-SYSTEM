package com.bankingsystem.model;

import com.bankingsystem.interfaces.Withdraw;

public class ChequeAccount extends Account implements Withdraw {

    private String companyName;
    private String companyAddress;

    public ChequeAccount(String accountNumber, double accountBalance,
                         String branch, String companyName,
                         String companyAddress) {

        super(accountNumber, accountBalance, branch);

if (companyName == null || companyName.trim().isEmpty()) {
    throw new IllegalArgumentException("Company name is required.");
}

if (companyAddress == null || companyAddress.trim().isEmpty()) {
    throw new IllegalArgumentException("Company address is required.");
}

        this.companyName = companyName;
        this.companyAddress = companyAddress;
    }

    @Override
    public void withdraw(double amount) {
        super.withdraw(amount);
    }

    @Override
    public void deposit(double amount) {
        super.deposit(amount);
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }
}