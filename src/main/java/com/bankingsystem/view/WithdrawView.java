package com.bankingsystem.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import com.bankingsystem.controller.AccountController;
import com.bankingsystem.model.Customer;

public class WithdrawView {

    private AccountController accountController;
    private Customer customer;
    private Runnable onBack;

    public WithdrawView(
            AccountController accountController,
            Customer customer,
            Runnable onBack) {

        this.accountController = accountController;
        this.customer = customer;
        this.onBack = onBack;
    }

    public Scene getScene() {

        Label heading = new Label("WITHDRAW MONEY");

        TextField accountNumberField = new TextField();
        accountNumberField.setPromptText("Enter Account Number");

        TextField amountField = new TextField();
        amountField.setPromptText("Enter Withdrawal Amount");

        Button withdrawButton = new Button("Withdraw");
        Button backButton = new Button("Back to Dashboard");

        Label messageLabel = new Label();

        withdrawButton.setOnAction(event -> {

            try {
                String accountNumber = accountNumberField.getText();
                double amount = Double.parseDouble(amountField.getText());

                accountController.withdrawMoney(
                    customer.getCustomerID(),
                    accountNumber,
                    amount
                );

                messageLabel.setText("Withdrawal successful!");

            } catch (NumberFormatException ex) {
                messageLabel.setText("Please enter a valid amount.");

            } catch (IllegalArgumentException |
                     UnsupportedOperationException ex) {
                messageLabel.setText(ex.getMessage());
            }
        });

        backButton.setOnAction(event -> onBack.run());

        VBox layout = new VBox(15);

        layout.getChildren().addAll(
            heading,
            accountNumberField,
            amountField,
            withdrawButton,
            backButton,
            messageLabel
        );

        layout.setStyle(
            "-fx-padding: 30; -fx-alignment: center;"
        );

        return new Scene(layout, 450, 400);
    }
}