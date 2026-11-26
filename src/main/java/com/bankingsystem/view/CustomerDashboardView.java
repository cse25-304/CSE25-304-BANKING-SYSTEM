package com.bankingsystem.view;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import com.bankingsystem.model.Customer;
import com.bankingsystem.dao.CustomerRepository;
import com.bankingsystem.controller.AccountController;
import javafx.stage.Stage;

public class CustomerDashboardView {

    private Customer customer;
private CustomerRepository customerRepository;
private Stage primaryStage;
private Runnable onLogout;
private AccountController accountController;

public CustomerDashboardView(
        Customer customer,
        CustomerRepository customerRepository,
        Stage primaryStage,
        Runnable onLogout) {

    this.customer = customer;
    this.customerRepository = customerRepository;
    this.primaryStage = primaryStage;
    this.onLogout = onLogout;

    this.accountController =
        new AccountController(customerRepository);
}

    public Scene getScene() {

        Label heading = new Label("CUSTOMER DASHBOARD");

        Label welcomeLabel = new Label(
            "Welcome, " + customer.getCustomerName() + "!"
        );

        Button viewAccountsButton = new Button("View My Accounts");

Button openAccountButton = new Button("Open New Account");

Button depositButton = new Button("Deposit Money");

Button withdrawButton = new Button("Withdraw Money");

Button interestButton = new Button("Pay Monthly Interest");

Button accountDetailsButton = new Button("Account Details");

Button logoutButton = new Button("Logout");

interestButton.setOnAction(event -> {

    try {
        String message = accountController.payMonthlyInterest(
    customer.getCustomerID()
);
        

        new javafx.scene.control.Alert(
            javafx.scene.control.Alert.AlertType.INFORMATION,
            message
        ).showAndWait();

    } catch (Exception e) {

        new javafx.scene.control.Alert(
            javafx.scene.control.Alert.AlertType.ERROR,
            e.getMessage()
        ).showAndWait();
    }
});

logoutButton.setOnAction(event -> {
    customer.logout();
    onLogout.run();
});

viewAccountsButton.setOnAction(event -> {

    ViewAccountsView view = new ViewAccountsView(
        accountController,
        () -> primaryStage.setScene(getScene())
    );

    primaryStage.setScene(view.getScene());
});

openAccountButton.setOnAction(event -> {

    OpenAccountView view = new OpenAccountView(
        accountController,
        () -> primaryStage.setScene(getScene())
    );

    primaryStage.setScene(view.getScene());
});

depositButton.setOnAction(event -> {

    DepositView view = new DepositView(
        accountController,
        customer,
        () -> primaryStage.setScene(getScene())
    );

    primaryStage.setScene(view.getScene());
});

withdrawButton.setOnAction(event -> {

    WithdrawView view = new WithdrawView(
        accountController,
        customer,
        () -> primaryStage.setScene(getScene())
    );

    primaryStage.setScene(view.getScene());
});

accountDetailsButton.setOnAction(event -> {

    AccountDetailsView view = new AccountDetailsView(
        customer,
        () -> primaryStage.setScene(getScene())
    );

    primaryStage.setScene(view.getScene());
});


String buttonStyle =
    "-fx-background-color: #2874a6; " +
    "-fx-text-fill: white; " +
    "-fx-font-size: 14px; " +
    "-fx-pref-width: 220px; " +
    "-fx-pref-height: 40px;";

viewAccountsButton.setStyle(buttonStyle);
openAccountButton.setStyle(buttonStyle);
depositButton.setStyle(buttonStyle);
withdrawButton.setStyle(buttonStyle);
interestButton.setStyle(buttonStyle);
accountDetailsButton.setStyle(buttonStyle);
logoutButton.setStyle(buttonStyle);

        VBox layout = new VBox(20);

        layout.getChildren().addAll(
    heading,
    welcomeLabel,
    viewAccountsButton,
    openAccountButton,
    depositButton,
    withdrawButton,
    interestButton,
    accountDetailsButton,
    logoutButton
);

        layout.setStyle(
            "-fx-padding: 30; -fx-alignment: center; -fx-background-color: #eaf2f8;"
        );

        return new Scene(layout, 600, 500);
    }
}