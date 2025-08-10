package com.bank.system;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Bank Account Management System ===");

        UserService userService = new UserService();
        userService.login();

        User user = new User();
        user.inputUser();

        AccountService accountService = new AccountService();
        accountService.createAccount();

        TransactionService transactionService = new TransactionService();
        transactionService.deposit();
        transactionService.withdraw();
        transactionService.transfer();

        InterestService interestService = new InterestService();
        interestService.calculateInterest();

        DBConnection db = new DBConnection();
        db.connect();

        System.out.println("=== Thank you for using the system ===");

        sc.close();
    }
}
