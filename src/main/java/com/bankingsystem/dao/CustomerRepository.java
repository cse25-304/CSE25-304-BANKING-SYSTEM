package com.bankingsystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.bankingsystem.model.Customer;
import com.bankingsystem.model.Individual;
import com.bankingsystem.model.Company;

public class CustomerRepository {

    public void addCustomer(Customer customer) {

        String sql = """
            INSERT INTO Customers (
                customerID, customerName, address, contactNumber,
                customerType, dateOfBirth, gender, occupation,
                customerSurname, taxID, registrationNumber
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, customer.getCustomerID());
            statement.setString(2, customer.getCustomerName());
            statement.setString(3, customer.getAddress());
            statement.setString(4, customer.getContactNumber());

            if (customer instanceof Individual individual) {
                statement.setString(5, "Individual");
                statement.setString(6,
                    new Date(individual.getDateOfBirth().getTime()).toString());
                statement.setString(7, individual.getGender());
                statement.setString(8, individual.getOccupation());
                statement.setString(9, individual.getCustomerSurname());
                statement.setNull(10, java.sql.Types.VARCHAR);
                statement.setNull(11, java.sql.Types.VARCHAR);

            } else if (customer instanceof Company company) {
                statement.setString(5, "Company");
                statement.setNull(6, java.sql.Types.VARCHAR);
                statement.setNull(7, java.sql.Types.VARCHAR);
                statement.setNull(8, java.sql.Types.VARCHAR);
                statement.setNull(9, java.sql.Types.VARCHAR);
                statement.setString(10, company.getTaxID());
                statement.setString(11, company.getRegistrationNumber());

            } else {
                throw new IllegalArgumentException("Unknown customer type.");
            }

            statement.executeUpdate();
            System.out.println("Customer saved successfully.");

        } catch (SQLException e) {
            System.out.println("Error saving customer: " + e.getMessage());
        }
    }

    public Customer findCustomerByID(String customerID) {

        String sql = "SELECT * FROM Customers WHERE customerID = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, customerID);

            ResultSet result = statement.executeQuery();

            if (result.next()) {
                return createCustomer(result);
            }

        } catch (SQLException e) {
            System.out.println("Error finding customer: " + e.getMessage());
        }

        return null;
    }

    public List<Customer> getAllCustomers() {

        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM Customers";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                customers.add(createCustomer(result));
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving customers: " + e.getMessage());
        }

        return customers;
    }

    private Customer createCustomer(ResultSet result) throws SQLException {

        String customerType = result.getString("customerType");

        if ("Individual".equals(customerType)) {
            return new Individual(
                result.getString("address"),
                result.getString("customerID"),
                result.getString("contactNumber"),
                result.getString("customerName"),
                Date.valueOf(result.getString("dateOfBirth")),
                result.getString("gender"),
                result.getString("occupation"),
                result.getString("customerSurname")
            );

        } else if ("Company".equals(customerType)) {
            return new Company(
                result.getString("address"),
                result.getString("customerID"),
                result.getString("contactNumber"),
                result.getString("customerName"),
                result.getString("taxID"),
                result.getString("registrationNumber")
            );
        }

        return null;
    }

    public void updateCustomer(Customer customer) {

    String sql = """
        UPDATE Customers
        SET customerName = ?, address = ?, contactNumber = ?
        WHERE customerID = ?
        """;

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, customer.getCustomerName());
        statement.setString(2, customer.getAddress());
        statement.setString(3, customer.getContactNumber());
        statement.setString(4, customer.getCustomerID());

        statement.executeUpdate();

        System.out.println("Customer updated successfully.");

    } catch (SQLException e) {
        System.out.println("Error updating customer: " + e.getMessage());
    }
}

public void deleteCustomer(String customerID) {

    String sql = "DELETE FROM Customers WHERE customerID = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, customerID);

        statement.executeUpdate();

        System.out.println("Customer deleted successfully.");

    } catch (SQLException e) {
        System.out.println("Error deleting customer: " + e.getMessage());
    }
}

}