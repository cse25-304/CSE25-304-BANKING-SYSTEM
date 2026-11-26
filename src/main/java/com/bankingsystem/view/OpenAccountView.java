package com.bankingsystem.view;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

import com.bankingsystem.controller.AccountController;

public class OpenAccountView {

    private AccountController accountController;
    private Runnable onBack;

    public OpenAccountView(AccountController accountController, Runnable onBack) {
    this.accountController = accountController;
    this.onBack = onBack;
}

    public Scene getScene() {

    Label titleLabel = new Label("OPEN ACCOUNT");

    TextField customerIDField = new TextField();
    customerIDField.setPromptText("Enter Customer ID");

    TextField accountNumberField = new TextField();
    accountNumberField.setPromptText("Enter Account Number");

    TextField initialDepositField = new TextField();
    initialDepositField.setPromptText("Enter Initial Deposit (BWP)");

    TextField branchField = new TextField();
    branchField.setPromptText("Enter Branch");



ComboBox<String> accountTypeComboBox = new ComboBox<>();

accountTypeComboBox.getItems().addAll(
    "Savings Account",
    "Investment Account",
    "Cheque Account"
);

accountTypeComboBox.setPromptText("Select Account Type");

TextField companyNameField = new TextField();
companyNameField.setPromptText("Enter Company Name");

TextField companyAddressField = new TextField();
companyAddressField.setPromptText("Enter Company Address");

companyNameField.setVisible(false);
companyNameField.setManaged(false);

companyAddressField.setVisible(false);
companyAddressField.setManaged(false);

Button openAccountButton = new Button("Open Account");
Button backButton = new Button("Back to Menu");

Label messageLabel = new Label();
messageLabel.setWrapText(true);
messageLabel.setMaxWidth(400);
messageLabel.setMinHeight(40);

accountTypeComboBox.setOnAction(event -> {

    boolean isChequeAccount =
        "Cheque Account".equals(accountTypeComboBox.getValue());

    companyNameField.setVisible(isChequeAccount);
    companyNameField.setManaged(isChequeAccount);

    companyAddressField.setVisible(isChequeAccount);
    companyAddressField.setManaged(isChequeAccount);
});

VBox layout = new VBox(15);

layout.setStyle("-fx-padding: 30; -fx-alignment: center;");

layout.getChildren().addAll(
    titleLabel,
    customerIDField,
    accountNumberField,
    initialDepositField,
    branchField,
    accountTypeComboBox,
    companyNameField,
    companyAddressField,
    openAccountButton,
    messageLabel,
    backButton
);

openAccountButton.setOnAction(event -> {

    String customerID = customerIDField.getText().trim();
    String accountNumber = accountNumberField.getText().trim();
    String branch = branchField.getText().trim();
    String accountType = accountTypeComboBox.getValue();

    if (customerID.isEmpty()
            || accountNumber.isEmpty()
            || initialDepositField.getText().trim().isEmpty()
            || branch.isEmpty()
            || accountType == null) {

        messageLabel.setText("Please fill in all required fields.");
        return;
    }

    try {

    double initialDeposit =
        Double.parseDouble(initialDepositField.getText().trim());

    if (initialDeposit <= 0) {
        messageLabel.setText("Initial deposit must be greater than zero.");
        return;
    }

        if (accountType.equals("Savings Account")) {

    accountController.openSavingsAccount(
        customerID,
        accountNumber,
        initialDeposit,
        branch
    );

}

else if (accountType.equals("Investment Account")) {

    accountController.openInvestmentAccount(
        customerID,
        accountNumber,
        initialDeposit,
        branch
    );

}

else if (accountType.equals("Cheque Account")) {

    String companyName = companyNameField.getText().trim();
    String companyAddress = companyAddressField.getText().trim();

    if (companyName.isEmpty() || companyAddress.isEmpty()) {
        messageLabel.setText("Please enter the company name and address.");
        return;
    }

    accountController.openChequeAccount(
        customerID,
        accountNumber,
        initialDeposit,
        branch,
        companyName,
        companyAddress
    );

}

messageLabel.setText("Account opened successfully! Account Number: " + accountNumber);

} catch (NumberFormatException ex) {

    messageLabel.setText("Please enter a valid deposit amount.");

} catch (IllegalArgumentException ex) {

    messageLabel.setText(ex.getMessage());
}

});
backButton.setOnAction(event -> onBack.run());
 return new Scene(layout, 500, 650);

}
}