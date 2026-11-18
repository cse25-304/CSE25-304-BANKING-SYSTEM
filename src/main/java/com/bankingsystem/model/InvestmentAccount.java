package com.bankingsystem.model;

import com.bankingsystem.interfaces.Withdraw;
import com.bankingsystem.interfaces.InterestBearing;

public class InvestmentAccount extends Account
        implements Withdraw, InterestBearing {

    private double interestRate = 0.05;

    public InvestmentAccount(String accountNumber, double accountBalance,
                             String branch) {

        super(accountNumber, accountBalance, branch);

        if (accountBalance < 500) {
            throw new IllegalArgumentException(
                "Investment account requires a minimum initial deposit of BWP 500."
            );
        }
    }

    @Override
    public void withdraw(double amount) {
        super.withdraw(amount);
    }

    @Override
    public double calculateMonthlyInterest() {
        return getBalance() * interestRate;
    }

    @Override
    public void deposit(double amount) {
        super.deposit(amount);
    }

    public double getInterestRate() {
        return interestRate;
    }
}