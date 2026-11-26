package com.bankingsystem.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:banking_system.db";

    public static Connection getConnection() throws SQLException {
        System.out.println("Database working directory: " + System.getProperty("user.dir"));
        return DriverManager.getConnection(URL);
    }

    public static void createTables() {
       String customerTable = """
    CREATE TABLE IF NOT EXISTS Customers (
        customerID TEXT PRIMARY KEY,
        customerName TEXT NOT NULL,
        address TEXT,
        contactNumber TEXT,
        customerType TEXT NOT NULL,
        dateOfBirth TEXT,
        gender TEXT,
        occupation TEXT,
        customerSurname TEXT,
        taxID TEXT,
        registrationNumber TEXT
    )
    """;

        String accountTable = """
    CREATE TABLE IF NOT EXISTS Accounts (
        accountNumber TEXT PRIMARY KEY,
        accountBalance REAL NOT NULL,
        branch TEXT,
        accountType TEXT NOT NULL,
        customerID TEXT,
        companyName TEXT,
        companyAddress TEXT,
        FOREIGN KEY (customerID) REFERENCES Customers(customerID)
    )
    """;

    String interestPaymentsTable = """
    CREATE TABLE IF NOT EXISTS InterestPayments (
        paymentID INTEGER PRIMARY KEY AUTOINCREMENT,
        accountNumber TEXT NOT NULL,
        paymentMonth TEXT NOT NULL,
        interestAmount REAL NOT NULL,
        FOREIGN KEY (accountNumber) REFERENCES Accounts(accountNumber),
        UNIQUE (accountNumber, paymentMonth)
    )
    """;

    String transactionsTable = """
    CREATE TABLE IF NOT EXISTS Transactions (
        transactionID INTEGER PRIMARY KEY AUTOINCREMENT,
        accountNumber TEXT NOT NULL,
        transactionType TEXT NOT NULL,
        amount REAL NOT NULL,
        transactionDate TEXT NOT NULL,
        FOREIGN KEY (accountNumber) REFERENCES Accounts(accountNumber)
    )
    """;

        try (Connection connection = getConnection();
             java.sql.Statement statement = connection.createStatement()) {

            statement.execute(customerTable);
            statement.execute(accountTable);
            statement.execute(interestPaymentsTable);
            statement.execute(transactionsTable);

            System.out.println("Database tables created successfully.");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}