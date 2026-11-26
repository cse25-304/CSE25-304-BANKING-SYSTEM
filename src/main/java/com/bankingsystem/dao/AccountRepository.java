package com.bankingsystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.time.YearMonth;

import com.bankingsystem.model.Account;
import com.bankingsystem.model.Customer;
import com.bankingsystem.model.SavingsAccount;
import com.bankingsystem.model.InvestmentAccount;
import com.bankingsystem.model.ChequeAccount;

public class AccountRepository {

    public void addAccount(Account account) {

    String sql = """
        INSERT INTO Accounts (
            accountNumber, accountBalance, branch,
            accountType, customerID, companyName, companyAddress
        )
        VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, account.getAccountNumber());
        statement.setDouble(2, account.getBalance());
        statement.setString(3, account.getBranch());
        statement.setString(5, account.getCustomerID());

        if (account instanceof SavingsAccount) {
            statement.setString(4, "Savings");
            statement.setNull(6, java.sql.Types.VARCHAR);
            statement.setNull(7, java.sql.Types.VARCHAR);

        } else if (account instanceof InvestmentAccount) {
            statement.setString(4, "Investment");
            statement.setNull(6, java.sql.Types.VARCHAR);
            statement.setNull(7, java.sql.Types.VARCHAR);

        } else if (account instanceof ChequeAccount cheque) {
            statement.setString(4, "Cheque");
            statement.setString(6, cheque.getCompanyName());
            statement.setString(7, cheque.getCompanyAddress());

        } else {
            throw new IllegalArgumentException("Unknown account type.");
        }

        statement.executeUpdate();
        System.out.println("Account saved successfully.");

    } catch (SQLException e) {
        System.out.println("Error saving account: " + e.getMessage());
    }
}

public List<Account> getAccountsByCustomerID(String customerID) {

    List<Account> accounts = new ArrayList<>();

    String sql = "SELECT * FROM Accounts WHERE customerID = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, customerID);

        ResultSet result = statement.executeQuery();

        while (result.next()) {

            String accountType = result.getString("accountType");
            String accountNumber = result.getString("accountNumber");
            double balance = result.getDouble("accountBalance");
            String branch = result.getString("branch");

            Account account = null;

            if ("Savings".equals(accountType)) {

                account = new SavingsAccount(
                    accountNumber, balance, branch
                );

            } else if ("Investment".equals(accountType)) {

                account = new InvestmentAccount(
                    accountNumber, balance, branch
                );

            } else if ("Cheque".equals(accountType)) {

                account = new ChequeAccount(
                    accountNumber,
                    balance,
                    branch,
                    result.getString("companyName"),
                    result.getString("companyAddress")
                );
            }

            if (account != null) {
                account.setCustomerID(customerID);
                accounts.add(account);
            }
        }

    } catch (SQLException e) {
        System.out.println("Error retrieving accounts: " + e.getMessage());
    }

    return accounts;
}

public void updateAccount(Account account) {

    String sql = "UPDATE Accounts SET accountBalance = ? WHERE accountNumber = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setDouble(1, account.getBalance());
        statement.setString(2, account.getAccountNumber());

        statement.executeUpdate();

        System.out.println("Account updated successfully.");

    } catch (SQLException e) {
        System.out.println("Error updating account: " + e.getMessage());
    }
}

public boolean recordInterestPayment(
        String accountNumber,
        String paymentMonth,
        double interestAmount) {

    String insertSQL = """
        INSERT INTO InterestPayments
        (accountNumber, paymentMonth, interestAmount)
        VALUES (?, ?, ?)
        """;

    String updateSQL = """
        UPDATE Accounts
        SET accountBalance = accountBalance + ?
        WHERE accountNumber = ?
        """;

    try (Connection connection = DatabaseConnection.getConnection()) {

        connection.setAutoCommit(false);

        try (PreparedStatement insert =
                 connection.prepareStatement(insertSQL);
             PreparedStatement update =
                 connection.prepareStatement(updateSQL)) {

            insert.setString(1, accountNumber);
            insert.setString(2, paymentMonth);
            insert.setDouble(3, interestAmount);
            insert.executeUpdate();

            update.setDouble(1, interestAmount);
            update.setString(2, accountNumber);
            update.executeUpdate();

            connection.commit();
            return true;

        } catch (SQLException e) {
            connection.rollback();

            if (e.getMessage().contains("UNIQUE constraint failed")) {
                return false;
            }

            System.out.println("Interest payment error: " + e.getMessage());
            return false;
        }

    } catch (SQLException e) {
        System.out.println("Database error: " + e.getMessage());
        return false;
    }
}

public void addTransaction(String accountNumber,
                           String transactionType,
                           double amount) {

    String sql = """
        INSERT INTO Transactions
        (accountNumber, transactionType, amount, transactionDate)
        VALUES (?, ?, ?, ?)
        """;

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, accountNumber);
        statement.setString(2, transactionType);
        statement.setDouble(3, amount);
        statement.setString(4,
            java.time.LocalDateTime.now().toString());

        statement.executeUpdate();

        System.out.println("Transaction saved successfully.");

    } catch (SQLException e) {
        throw new RuntimeException(
            "Error saving transaction: " + e.getMessage(), e);
    }
}

public void deleteAccount(String accountNumber) {

    String sql = "DELETE FROM Accounts WHERE accountNumber = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, accountNumber);

        statement.executeUpdate();

        System.out.println("Account deleted successfully.");

    } catch (SQLException e) {
        System.out.println("Error deleting account: " + e.getMessage());
    }
}

}