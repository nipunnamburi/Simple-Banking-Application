package com.simple_banking_application.controller;

import com.simple_banking_application.dao.FileDatabase;
import com.simple_banking_application.model.Account;

import java.util.HashMap;

public class BankController {

    private final HashMap<String, Account> accounts;

    public BankController() {
        accounts = FileDatabase.loadAccounts();
    }

    public boolean createAccount(String username, String password) {
        if (accounts.containsKey(username)) return false;

        accounts.put(username, new Account(username, password));
        save();
        return true;
    }

    public Account login(String username, String password) {
        if (!accounts.containsKey(username)) return null;

        Account acc = accounts.get(username);
        return acc.getPassword().equals(password) ? acc : null;
    }

    public void save() {
        FileDatabase.saveAccounts(accounts);
    }
}
