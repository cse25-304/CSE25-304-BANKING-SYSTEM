package com.bankingsystem.view;

import com.bankingsystem.model.Account;
import com.bankingsystem.model.Customer;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class AccountDetailsView {

    private Customer customer;
    private Runnable onBack;

    public AccountDetailsView(Customer customer, Runnable onBack) {
        this.customer = customer;
        this.onBack = onBack;
    }

    public Scene getScene() {

        Label heading = new Label("ACCOUNT DETAILS");

        Label nameLabel = new Label(
            "Customer Name: " + customer.getCustomerName()
        );

        Label idLabel = new Label(
            "Customer ID: " + customer.getCustomerID()
        );

        Label addressLabel = new Label(
            "Address: " + customer.getAddress()
        );

        Label contactLabel = new Label(
            "Contact Number: " + customer.getContactNumber()
        );

        VBox layout = new VBox(15);

        layout.getChildren().addAll(
            heading,
            nameLabel,
            idLabel,
            addressLabel,
            contactLabel
        );

        for (Account account : customer.getAccount()) {

            Label accountLabel = new Label(
                "Account Type: " + account.getClass().getSimpleName()
                + " | Account Number: " + account.getAccountNumber()
                + " | Balance: BWP " + account.getBalance()
                + " | Branch: " + account.getBranch()
            );

            layout.getChildren().add(accountLabel);
        }

        Button backButton = new Button("Back to Dashboard");

        backButton.setOnAction(event -> onBack.run());

        layout.getChildren().add(backButton);

        layout.setStyle(
            "-fx-padding: 30; -fx-alignment: center;"
        );

        return new Scene(layout, 650, 500);
    }
}