package com.bankingsystem.model;

import com.bankingsystem.interfaces.InterestBearing;

public class SavingsAccount extends Account implements InterestBearing {

    private double interestRate = 0.0005;

    public SavingsAccount(String accountNumber, double accountBalance,
                          String branch) {
        super(accountNumber, accountBalance, branch);
    }

    @Override
    public double calculateMonthlyInterest() {
        return getBalance() * interestRate;
    }

    @Override
    public void deposit(double amount) {
        super.deposit(amount);
    }


@Override
public void withdraw(double amount) {
    throw new UnsupportedOperationException(
        "Withdrawals are not allowed from a Savings Account."
    );
}


    public double getInterestRate() {
        return interestRate;
    }
}