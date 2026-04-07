package com.bptn.mini_banking_app.service;

import java.util.Collection;
import java.util.Scanner;
import com.bptn.mini_banking_app.model.AccountModel;

public class AuthService {

    private static final String ADMIN_PIN = "1234";
    private Scanner scanner = new Scanner(System.in);

    /**
     * ADMIN LOGIN
     * @param
     * @return boolean
     */
    public boolean adminLogin() {
        System.out.println("===== ADMIN LOGIN =====");

        int attempts = 1;

        do {
            System.out.print("Enter Admin PIN: ");
            String pin = scanner.nextLine();

            if (pin.equals(ADMIN_PIN)) {
                System.out.println("Admin login successful!");
                return true;
            }

            System.out.println("Incorrect PIN. Attempt " + attempts + "/3");

            attempts++;

        } while (attempts <= 3);

        System.out.println("Too many failed attempts.");
        return false;
    }

    /**
     * CUSTOMER LOGIN
     * @param accounts, accountNumber, pin
     * @return boolean
     */
    public AccountModel customerLogin(Collection<AccountModel> accounts, String accountNumber, String pin) {

        System.out.println("===== CUSTOMER LOGIN =====");

        int attempts = 1;

        do {

            for (AccountModel account : accounts) {
                if (account.getAccountNumber().equals(accountNumber) && account.getPin().equals(pin)) {
                    System.out.println("Customer login successful! Welcome " + account.getOwner());
                    return account;
                }
            }

            System.out.println("Invalid credentials. Attempt " + attempts + "/3");

            if (attempts < 3) {
                System.out.print("Enter Account Number: ");
                accountNumber = scanner.nextLine();

                System.out.print("Enter PIN: ");
                pin = scanner.nextLine();
            }

            attempts++;

        } while (attempts <= 3);

        System.out.println("Too many failed attempts...");
        return null;
    }
}
