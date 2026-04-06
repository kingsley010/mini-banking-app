package com.bptn.mini_banking_app.service;

import java.util.Map;
import java.util.Scanner;
import com.bptn.mini_banking_app.model.AccountModel;

public class AuthService {

    private static final String ADMIN_PIN = "1234";
    private Scanner scanner = new Scanner(System.in);

    public boolean adminLogin() {
        System.out.println("===== ADMIN LOGIN =====");
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter Admin PIN: ");
            String pin = scanner.nextLine();
            if (pin.equals(ADMIN_PIN)) {
                System.out.println("Admin login successful!");
                return true;
            }
            System.out.println("Incorrect PIN. Attempt " + i + "/3");
        }
        System.out.println("Too many failed attempts.");
        return false;
    }

    public AccountModel customerLogin(Map<Integer, AccountModel> accounts) {
        System.out.println("===== CUSTOMER LOGIN =====");
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter Account ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();
            AccountModel account = accounts.get(id);
            if (account != null && account.getPin().equals(pin)) {
                System.out.println("Customer login successful! Welcome " + account.getOwner());
                return account;
            }
            System.out.println("Invalid credentials. Attempt " + i + "/3");
        }
        System.out.println("Too many failed attempts.");
        return null;
    }
}
