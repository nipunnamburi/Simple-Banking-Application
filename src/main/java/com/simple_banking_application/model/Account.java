package com.simple_banking_application.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Account implements Serializable {

    private final String username;
    private final String password;
    private double balance;
    private final List<String> transactions;

    public Account(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
        transactions.add("Account created.");
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public double getBalance() { return balance; }
    public List<String> getTransactions() { return transactions; }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            transactions.add("Failed withdrawal: " + amount);
            return false;
        }
        balance -= amount;
        transactions.add("Withdrew: " + amount);
        return true;
    }
}
