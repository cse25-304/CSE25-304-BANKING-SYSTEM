package com.bankingsystem.view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import java.util.Date;
import java.time.ZoneId;
import com.bankingsystem.model.Individual;

public class MainView extends Application {

    @Override
    public void start(Stage primaryStage) {

        Label heading = new Label("BANKING SYSTEM");
        heading.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #154360;");

        Button registerButton = new Button("Register Customer");
        String buttonStyle = "-fx-background-color: #2874a6; "
        + "-fx-text-fill: white; "
        + "-fx-font-size: 14px; "
        + "-fx-pref-width: 200px; "
        + "-fx-pref-height: 40px;";

        

        Button loginButton = new Button("Login");
        Button openAccountButton = new Button("Open Account");
        Button viewAccountsButton = new Button("View Accounts");
        Button exitButton = new Button("Exit");
        registerButton.setStyle(buttonStyle);
         loginButton.setStyle(buttonStyle);
         openAccountButton.setStyle(buttonStyle);
         viewAccountsButton.setStyle(buttonStyle);
         exitButton.setStyle(buttonStyle);



       VBox layout = new VBox(20);
       layout.setStyle("-fx-padding: 30; -fx-alignment: center; -fx-background-color: #eaf2f8;");
        layout.getChildren().addAll(
         heading,
         registerButton,
         loginButton,
         openAccountButton,
         viewAccountsButton,
         exitButton
);

registerButton.setOnAction(e -> {
    Label message = new Label("CUSTOMER REGISTRATION");

TextField customerIDField = new TextField();
customerIDField.setPromptText("Enter Customer ID");

TextField firstNameField = new TextField();
firstNameField.setPromptText("Enter First Name");

TextField surnameField = new TextField();
surnameField.setPromptText("Enter Surname");

TextField addressField = new TextField();
addressField.setPromptText("Enter Address");

TextField contactField = new TextField();
contactField.setPromptText("Enter Contact Number");

DatePicker dateOfBirthPicker = new DatePicker();
dateOfBirthPicker.setPromptText("Select Date of Birth");

ComboBox<String> genderComboBox = new ComboBox<>();
genderComboBox.getItems().addAll("Male", "Female");
genderComboBox.setPromptText("Select Gender");

TextField occupationField = new TextField();
occupationField.setPromptText("Enter Occupation");

Button submitButton = new Button("Register Customer");
submitButton.setStyle(buttonStyle);

Label resultLabel = new Label();
resultLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");

    VBox registrationLayout = new VBox(20);
    registrationLayout.setStyle("-fx-padding: 30; -fx-alignment: center;");
 registrationLayout.getChildren().addAll(
    message,
    customerIDField,
    firstNameField,
    surnameField,
    addressField,
    contactField,
    dateOfBirthPicker,
    genderComboBox,
    occupationField,
    submitButton,
    resultLabel
);

submitButton.setOnAction(event -> {
    if (customerIDField.getText().isEmpty()
            || firstNameField.getText().isEmpty()
            || surnameField.getText().isEmpty()
            || addressField.getText().isEmpty()
            || contactField.getText().isEmpty()
            || dateOfBirthPicker.getValue() == null
            || genderComboBox.getValue() == null
            || occupationField.getText().isEmpty()) {

        resultLabel.setText("Please fill in all fields.");
        return;
    }

    Date dateOfBirth = Date.from(
    dateOfBirthPicker.getValue()
        .atStartOfDay(ZoneId.systemDefault())
        .toInstant()
);

Individual individual = new Individual(
    addressField.getText(),
    customerIDField.getText(),
    contactField.getText(),
    firstNameField.getText(),
    dateOfBirth,
    genderComboBox.getValue(),
    occupationField.getText(),
    surnameField.getText()
);

resultLabel.setText(
    "Customer registered successfully!\n"
    + "Customer ID: " + individual.getCustomerID()
    + "\nName: " + individual.getCustomerName()
    + " " + individual.getCustomerSurname()
);
});

    Scene registrationScene = new Scene(registrationLayout, 600, 600);
    primaryStage.setScene(registrationScene);
});

        exitButton.setOnAction(e -> primaryStage.close());
        Scene scene = new Scene(layout, 600, 400);

        primaryStage.setTitle("Banking System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}