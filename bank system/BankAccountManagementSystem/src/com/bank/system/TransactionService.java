package com.bank.system;


import java.util.Scanner;

import java.util.Scanner;

public class TransactionService {
    public void deposit() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        System.out.println(amount + " deposited successfully.");
    }

    public void withdraw() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        System.out.println(amount + " withdrawn successfully.");
    }

    public void transfer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();
        sc.nextLine();  // clear buffer
        System.out.print("Enter destination account: ");
        String destAccount = sc.nextLine();
        System.out.println(amount + " transferred successfully to " + destAccount + ".");
    }
}


