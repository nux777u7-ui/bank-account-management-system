package com.bank.system;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public void connect() {
        try {
            String url = "jdbc:mysql://localhost:3306/bank_system"; 
            String username = "root";                        
            String password = "Sooraj@12345";                      
            Connection db = DriverManager.getConnection(url, username, password);

            System.out.println("Connected to database with username: " + username + " and password: " + password);

            db.close();
        } catch (Exception e) {
            System.out.println("Could not connect to database.");
        }
    }
}
