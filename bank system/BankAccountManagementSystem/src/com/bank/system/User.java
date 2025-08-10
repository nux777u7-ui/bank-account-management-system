package com.bank.system;

public class User {
    int userId;
    String username;
    String password;

    public void inputUser() {
        System.out.println("User details are being collected.");
    }

    public void displayUser() {
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
    }
}
