package com.bank.system;

import java.util.Scanner;

private class UserService {
    private void login() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        System.out.println("Login successful! Welcome, " + username);
    }
}




