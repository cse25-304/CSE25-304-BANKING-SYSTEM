package com.bankingsystem.controller;

import com.bankingsystem.model.Account;
import java.util.List;
import com.bankingsystem.model.Customer;
import com.bankingsystem.model.SavingsAccount;
import com.bankingsystem.model.InvestmentAccount;
import com.bankingsystem.model.ChequeAccount;
import com.bankingsystem.dao.CustomerRepository;
import com.bankingsystem.dao.AccountRepository;
import com.bankingsystem.interfaces.InterestBearing;
import java.time.YearMonth;

public class AccountController {

    private CustomerRepository customerRepository;
    private AccountRepository accountRepository;

    public AccountController(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
    this.accountRepository = new AccountRepository();
}

    public Customer findCustomer(String customerID) {
    return customerRepository.findCustomerByID(customerID);
}

public void openSavingsAccount(String customerID,
                               String accountNumber,
                               double initialDeposit,
                               String branch) {

    Customer customer = findCustomer(customerID);

    if (customer == null) {
        throw new IllegalArgumentException("Customer not found.");
    }

    SavingsAccount account = new SavingsAccount(
        accountNumber,
        initialDeposit,
        branch
    );

    customer.openAccount(account);
    accountRepository.addAccount(account);
}

public void openInvestmentAccount(String customerID,
                                  String accountNumber,
                                  double initialDeposit,
                                  String branch) {

    Customer customer = findCustomer(customerID);

    if (customer == null) {
        throw new IllegalArgumentException("Customer not found.");
    }

    InvestmentAccount account = new InvestmentAccount(
        accountNumber,
        initialDeposit,
        branch
    );

    customer.openAccount(account);
    accountRepository.addAccount(account);
}

public void openChequeAccount(String customerID,
                              String accountNumber,
                              double initialDeposit,
                              String branch,
                              String companyName,
                              String companyAddress) {

    Customer customer = findCustomer(customerID);

    if (customer == null) {
        throw new IllegalArgumentException("Customer not found.");
    }

    ChequeAccount account = new ChequeAccount(
        accountNumber,
        initialDeposit,
        branch,
        companyName,
        companyAddress
    );

    customer.openAccount(account);
    accountRepository.addAccount(account);
}

public List<Account> viewCustomerAccounts(String customerID) {

    Customer customer = findCustomer(customerID);

    if (customer == null) {
        throw new IllegalArgumentException("Customer not found.");
    }

    return accountRepository.getAccountsByCustomerID(customerID);
}

public void depositMoney(String customerID,
                         String accountNumber,
                         double amount) {

    Customer customer = findCustomer(customerID);

    if (customer == null) {
        throw new IllegalArgumentException("Customer not found.");
    }

    List<Account> accounts =
        accountRepository.getAccountsByCustomerID(customerID);

    for (Account account : accounts) {

        if (account.getAccountNumber().equals(accountNumber)) {

            account.deposit(amount);

            accountRepository.updateAccount(account);

            accountRepository.addTransaction(
    accountNumber, "Deposit", amount
);

            return;
        }
    }

    throw new IllegalArgumentException("Account not found.");
}

public void withdrawMoney(String customerID,
                          String accountNumber,
                          double amount) {

    Customer customer = findCustomer(customerID);

    if (customer == null) {
        throw new IllegalArgumentException("Customer not found.");
    }

    List<Account> accounts =
        accountRepository.getAccountsByCustomerID(customerID);

    for (Account account : accounts) {

        if (account.getAccountNumber().equals(accountNumber)) {

            account.withdraw(amount);

            accountRepository.updateAccount(account);


          accountRepository.addTransaction(
    accountNumber, "Withdrawal", amount
);

            return;
        }
    }

    throw new IllegalArgumentException("Account not found.");
}

public String payMonthlyInterest(String customerID) {

    Customer customer = findCustomer(customerID);

    if (customer == null) {
        throw new IllegalArgumentException("Customer not found.");
    }

    List<Account> accounts =
        accountRepository.getAccountsByCustomerID(customerID);

    String paymentMonth = YearMonth.now().toString();

    int paid = 0;
    int alreadyPaid = 0;

    for (Account account : accounts) {

        if (account instanceof InterestBearing interestAccount) {

            double interest =
                interestAccount.calculateMonthlyInterest();

            boolean successful =
                accountRepository.recordInterestPayment(
                    account.getAccountNumber(),
                    paymentMonth,
                    interest
                );

            if (successful) {
                paid++;
            } else {
                alreadyPaid++;
            }
        }
    }

    return "Interest payments completed. Accounts paid: "
        + paid + ". Already paid this month: " + alreadyPaid + ".";
}

}