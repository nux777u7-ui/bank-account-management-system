package com.bank.system;

import java.util.Scanner;

public class InterestService {
    public void calculateInterest() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal amount (P): ");
        double p = sc.nextDouble();

        System.out.print("Enter Time (T in years): ");
        double t = sc.nextDouble();

        System.out.print("Enter Rate of Interest (R%): ");
        double r = sc.nextDouble();

        double interest = (p * t * r) / 100;
        System.out.println("Interest: " + interest);
    }
}



