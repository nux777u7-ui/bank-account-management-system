package com.bank.system;

public class Transaction {
    int transactionId;
    int accountId;
    String type;
    double amount;
    String date;

    public void displayTransaction() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Account ID: " + accountId);
        System.out.println("Type: " + type);
        System.out.println("Amount: " + amount);
        System.out.println("Date: " + date);
    }
}
