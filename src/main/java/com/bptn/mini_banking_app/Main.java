package com.bptn.mini_banking_app;

import java.util.Scanner;

import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.service.AuthService;
import com.bptn.mini_banking_app.service.BankService;
import com.bptn.mini_banking_app.ui.AdminMenuUI;
import com.bptn.mini_banking_app.ui.ColorsUI;
import com.bptn.mini_banking_app.ui.CustomerMenuUI;
import com.bptn.mini_banking_app.util.SignUpValidationHelperUtil;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        BankService bank = new BankService();
        AuthService auth = new AuthService();
        Scanner scanner = new Scanner(System.in);
        
        // Add mock accounts for transfers
        // CIBC
        bank.mockAccounts(new AccountModel("6101234567", "King", "0000"));
        // TD
        bank.mockAccounts(new AccountModel("5129876543", "Jeff", "0000"));
        // BMO
        bank.mockAccounts(new AccountModel("3145556666", "Aquib", "0000"));

        boolean running = true;
        boolean adminVisible = false;
        final String SECRET_COMMAND = "unlock123";

        while (running) {
            System.out.println(ColorsUI.BLUE + "\n===== MINI BANKING SYSTEM =====" + ColorsUI.RESET);

            Map<Integer, String> menuMap = new LinkedHashMap<>();
            int optionNumber = 1;

            menuMap.put(optionNumber++, "Customer Sign Up");
            menuMap.put(optionNumber++, "Customer Login");
            if (adminVisible) {
            	menuMap.put(optionNumber++, "Admin Login");
            } 
            menuMap.put(optionNumber, "Exit");

            // Display menu
            for (Map.Entry<Integer, String> entry : menuMap.entrySet()) {
                System.out.println(ColorsUI.CYAN + entry.getKey() + ". " + entry.getValue() + ColorsUI.RESET);
            }

            System.out.print(ColorsUI.YELLOW + "Choose option (or type secret code): " + ColorsUI.RESET);
            String input = scanner.nextLine();

            // Secret administrator unlock
            if (!adminVisible && input.equalsIgnoreCase(SECRET_COMMAND)) {
                adminVisible = true;
                System.out.println(ColorsUI.GREEN + "Admin access unlocked!" + ColorsUI.RESET);
                continue;
            }

            int option;
            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(ColorsUI.RED + "Invalid input. Try again." + ColorsUI.RESET);
                continue;
            }

            String selected = menuMap.get(option);
            if (selected == null) {
                System.out.println(ColorsUI.RED + "Invalid choice. Try again." + ColorsUI.RESET);
                continue;
            }

            switch (selected) {
                // SIGN UP
                case "Customer Sign Up":
                    System.out.println(ColorsUI.BLUE + "\n=== CUSTOMER SIGN UP ===" + ColorsUI.RESET);

                    String name;
                    while (true) {
                        System.out.print("Enter your name: ");
                        name = scanner.nextLine();

                        // Only letters (allow space if needed)
                        if (name != null && name.matches("^[A-Za-z ]+$")) {
                            break;
                        }

                        System.out.println(ColorsUI.RED +
                                "Invalid name! Only letters allowed." +
                                ColorsUI.RESET);
                    }

                    String pin;
                    while (true) {
                        System.out.print("Set a 4-digit PIN: ");
                        pin = scanner.nextLine();

                        // Exactly 4 digits
                        if (pin != null && pin.matches("^\\d{4}$")) {
                            break;
                        }

                        System.out.println(ColorsUI.RED +
                                "Invalid PIN! Must be exactly 4 digits." +
                                ColorsUI.RESET);
                    }

                    AccountModel newAcc = bank.createAccount(name, pin);

                    System.out.println(ColorsUI.GREEN + "Account created! Your Account Number is: " + newAcc.getAccountNumber() +
                            ColorsUI.RESET);
                    break;

                // LOGIN
                case "Customer Login":
                    if (bank.getAllAccounts().isEmpty()) {
                        System.out.println(ColorsUI.RED + "Not signed up?. Please sign up first!" + ColorsUI.RESET);
                        break;
                    }

                    System.out.print("Enter Account Number: ");
                    String accountNumber = scanner.nextLine();

                    System.out.print("Enter PIN: ");
                    String loginPin = scanner.nextLine();

                    AccountModel account = auth.customerLogin(bank.getAllAccounts(), accountNumber, loginPin);

                    if (account != null) {
                        System.out.println(ColorsUI.GREEN + "Login successful!" + ColorsUI.RESET);
                        bank.mockAccounts(account);
                        CustomerMenuUI.show(bank, account);
                    } else {
                        System.out.println(ColorsUI.RED + "Invalid credentials!" + ColorsUI.RESET);
                    }
                    break;

                case "Admin Login":
                    if (auth.adminLogin()) {
                        AdminMenuUI.show(bank);
                    }
                    break;
                case "Exit":
                    running = false;
                    break;
            }
        }

        System.out.println(ColorsUI.MAGENTA + "Exiting system... Goodbye!" + ColorsUI.RESET);
    }
}
