package com.bankingsystem.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import com.bankingsystem.controller.AccountController;
import com.bankingsystem.model.Customer;

public class DepositView {

    private AccountController accountController;
    private Customer customer;
    private Runnable onBack;

    public DepositView(
            AccountController accountController,
            Customer customer,
            Runnable onBack) {

        this.accountController = accountController;
        this.customer = customer;
        this.onBack = onBack;
    }

    public Scene getScene() {

        Label heading = new Label("DEPOSIT MONEY");

        TextField accountNumberField = new TextField();
        accountNumberField.setPromptText("Enter Account Number");

        TextField amountField = new TextField();
        amountField.setPromptText("Enter Deposit Amount");

        Button depositButton = new Button("Deposit");
        Button backButton = new Button("Back to Dashboard");

        Label messageLabel = new Label();

        depositButton.setOnAction(event -> {

            try {
                String accountNumber = accountNumberField.getText();
                double amount = Double.parseDouble(amountField.getText());

                accountController.depositMoney(
                    customer.getCustomerID(),
                    accountNumber,
                    amount
                );

                messageLabel.setText("Deposit successful!");

            } catch (NumberFormatException ex) {
                messageLabel.setText("Please enter a valid amount.");

            } catch (IllegalArgumentException ex) {
                messageLabel.setText(ex.getMessage());
            }
        });

        backButton.setOnAction(event -> onBack.run());

        VBox layout = new VBox(15);

        layout.getChildren().addAll(
            heading,
            accountNumberField,
            amountField,
            depositButton,
            backButton,
            messageLabel
        );

        layout.setStyle(
            "-fx-padding: 30; -fx-alignment: center;"
        );

        return new Scene(layout, 450, 400);
    }
}