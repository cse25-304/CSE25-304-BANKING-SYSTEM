package com.bankingsystem.view;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import com.bankingsystem.controller.AccountController;
import com.bankingsystem.model.Account;
import java.util.List;

public class ViewAccountsView {

    private AccountController accountController;
    private Runnable onBack;

   public ViewAccountsView(AccountController accountController, Runnable onBack) {
    this.accountController = accountController;
    this.onBack = onBack;
}
public Scene getScene() {

    Label titleLabel = new Label("VIEW CUSTOMER ACCOUNTS");

    TextField customerIDField = new TextField();
    customerIDField.setPromptText("Enter Customer ID");

    Button searchButton = new Button("View Accounts");
    Button backButton = new Button("Back to Menu");

    Label messageLabel = new Label();
    messageLabel.setWrapText(true);
    messageLabel.setMaxWidth(450);

    VBox layout = new VBox(20);

layout.setStyle("-fx-padding: 30; -fx-alignment: center;");

layout.getChildren().addAll(
    titleLabel,
    customerIDField,
    searchButton,
    messageLabel,
    backButton
);

searchButton.setOnAction(event -> {

    String customerID = customerIDField.getText().trim();

    if (customerID.isEmpty()) {
        messageLabel.setText("Please enter a Customer ID.");
        return;
    }

    try {

    List<Account> accounts =
        accountController.viewCustomerAccounts(customerID);

    if (accounts.isEmpty()) {
        messageLabel.setText("This customer has no accounts yet.");
        return;
    }

StringBuilder accountDetails = new StringBuilder();

for (Account account : accounts) {

    accountDetails.append("Account Number: ")
        .append(account.getAccountNumber())
        .append("\n");

    accountDetails.append("Account Type: ")
        .append(account.getClass().getSimpleName())
        .append("\n");

    accountDetails.append("Balance: BWP ")
        .append(account.getBalance())
        .append("\n");

    accountDetails.append("Branch: ")
        .append(account.getBranch())
        .append("\n\n");
}

messageLabel.setText(accountDetails.toString());

} catch (IllegalArgumentException ex) {

    messageLabel.setText(ex.getMessage());
}

});
backButton.setOnAction(event -> onBack.run());
return new Scene(layout, 550, 500);
}    

}