package com.bankingsystem.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import com.bankingsystem.controller.LoginController;
import com.bankingsystem.model.Customer;
import javafx.stage.Stage;

public class LoginView {

private LoginController loginController;
private Stage primaryStage;
private Runnable onLogout;
public LoginView(LoginController loginController, Stage primaryStage, Runnable onLogout) { 
    this.loginController = loginController;
    this.primaryStage = primaryStage;
    this.onLogout = onLogout;
}

public Scene getScene() {
    Label titleLabel = new Label("CUSTOMER LOGIN");
    TextField customerIDField = new TextField();
customerIDField.setPromptText("Enter Customer ID");
Button loginButton = new Button("Login");
Label messageLabel = new Label();
VBox layout = new VBox(15);
layout.getChildren().addAll(
        titleLabel,
        customerIDField,
        loginButton,
        messageLabel
);
layout.setSpacing(15);
layout.setStyle("-fx-padding: 30; -fx-alignment: center;");

loginButton.setOnAction(event -> {
    String customerID = customerIDField.getText();

    if (loginController.login(customerID)) {

    Customer customer =
        loginController.getLoggedInCustomer(customerID);

    CustomerDashboardView dashboard =
    new CustomerDashboardView(
        customer,
        loginController.getCustomerRepository(),
        primaryStage,
        onLogout
    );
    primaryStage.setScene(dashboard.getScene());

} else {
    messageLabel.setText("Invalid Customer ID!");
}
});
return new Scene(layout, 400, 300);

}

}