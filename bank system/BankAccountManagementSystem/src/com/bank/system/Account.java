package com.bank.system;

public class Account {
    int accountId;
    String accountHolder;
    double balance;

    public void displayAccount() {
        System.out.println("Account ID: " + accountId);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}


