package com.simple_banking_application.view;

import com.simple_banking_application.controller.BankController;
import com.simple_banking_application.model.Account;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BankGUI extends Application {

    private final BankController controller = new BankController();
    private Account loggedIn;

    @Override
    public void start(Stage stage) {
        stage.setTitle("Simple Banking App - JavaFX 25");

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Label title = new Label("Banking System");
        title.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");

        TextField username = new TextField();
        username.setPromptText("Username");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Button login = new Button("Login");
        Button signup = new Button("Create Account");

        Label msg = new Label();

        login.setOnAction(e -> {
            loggedIn = controller.login(username.getText(), password.getText());
            if (loggedIn == null) {
                msg.setText("Invalid login!");
            } else {
                showDashboard(stage);
            }
        });

        signup.setOnAction(e -> {
            boolean ok = controller.createAccount(username.getText(), password.getText());
            msg.setText(ok ? "Account created!" : "Username already exists!");
        });

        root.getChildren().addAll(title, username, password, login, signup, msg);

        stage.setScene(new Scene(root, 400, 350));
        stage.show();
    }

    private void showDashboard(Stage stage) {
        VBox box = new VBox(15);
        box.setPadding(new Insets(20));
        box.setAlignment(Pos.TOP_CENTER);

        Label welcome = new Label("Welcome, " + loggedIn.getUsername());
        welcome.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        Label balance = new Label("Balance: ₹" + loggedIn.getBalance());
        balance.setStyle("-fx-font-size: 14;");

        TextField amount = new TextField();
        amount.setPromptText("Amount");

        Button deposit = new Button("Deposit");
        Button withdraw = new Button("Withdraw");
        Button history = new Button("View Transactions");

        Label msg = new Label();

        deposit.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(amount.getText());
                loggedIn.deposit(amt);
                msg.setText("Deposit successful!");
                balance.setText("Balance: ₹" + loggedIn.getBalance());
                controller.save();
            } catch (Exception ex) {
                msg.setText("Invalid amount!");
            }
        });

        withdraw.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(amount.getText());
                if (loggedIn.withdraw(amt)) {
                    msg.setText("Withdrawal successful!");
                } else {
                    msg.setText("Insufficient balance!");
                }
                balance.setText("Balance: ₹" + loggedIn.getBalance());
                controller.save();
            } catch (Exception ex) {
                msg.setText("Invalid amount!");
            }
        });

        history.setOnAction(e -> {
            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setTitle("Transaction History");
            a.setHeaderText("History");
            a.setContentText(String.join("\n", loggedIn.getTransactions()));
            a.show();
        });

        box.getChildren().addAll(welcome, balance, amount, deposit, withdraw, history, msg);

        stage.setScene(new Scene(box, 400, 450));
    }
}
