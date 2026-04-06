package com.bptn.mini_banking_app;

import java.util.Scanner;

import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.service.AuthService;
import com.bptn.mini_banking_app.service.BankService;
import com.bptn.mini_banking_app.ui.AdminMenuUI;
import com.bptn.mini_banking_app.ui.ColorsUI;
import com.bptn.mini_banking_app.ui.CustomerMenuUI;
import com.bptn.mini_banking_app.util.ScreenUtil;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        BankService bank = new BankService();
        AuthService auth = new AuthService();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        boolean adminVisible = false;
        final String SECRET_COMMAND = "unlock123";

        while (running) {
            System.out.println(ColorsUI.BLUE + "\n=== MINI BANKING SYSTEM ===" + ColorsUI.RESET);

            Map<Integer, String> menuMap = new LinkedHashMap<>();
            int optionNumber = 1;

            menuMap.put(optionNumber++, "Customer Sign Up");
            menuMap.put(optionNumber++, "Customer Login");
            if (adminVisible) menuMap.put(optionNumber++, "Admin Login");
            menuMap.put(optionNumber, "Exit");

            // Display menu
            for (Map.Entry<Integer, String> entry : menuMap.entrySet()) {
                System.out.println(ColorsUI.CYAN + entry.getKey() + ". " + entry.getValue() + ColorsUI.RESET);
            }

            System.out.print(ColorsUI.YELLOW + "Choose option (or type secret code): " + ColorsUI.RESET);
            String input = scanner.nextLine();

            // 🔐 Secret admin unlock
            if (!adminVisible && input.equalsIgnoreCase(SECRET_COMMAND)) {
                adminVisible = true;
                System.out.println(ColorsUI.GREEN + "🔑 Admin access unlocked!" + ColorsUI.RESET);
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

                // ✅ SIGN UP
                case "Customer Sign Up":
                    System.out.println(ColorsUI.BLUE + "\n=== CUSTOMER SIGN UP ===" + ColorsUI.RESET);

                    System.out.print("Enter your name: ");
                    String name = scanner.nextLine();

                    System.out.print("Set a 4-digit PIN: ");
                    String pin = scanner.nextLine();

                    AccountModel newAcc = bank.createAccount(name, pin);

                    System.out.println(ColorsUI.GREEN +
                            "✅ Account created! Your Account Number is: " +
                            newAcc.getAccountNumber() +
                            ColorsUI.RESET);
                    break;

                // ✅ LOGIN
                case "Customer Login":
                    if (bank.getAllAccounts().isEmpty()) {
                        System.out.println(ColorsUI.RED +
                                "No accounts exist. Please sign up first!" +
                                ColorsUI.RESET);
                        break;
                    }

                    System.out.print("Enter Account Number: ");
                    String accNumber = scanner.nextLine();

                    System.out.print("Enter PIN: ");
                    String loginPin = scanner.nextLine();

                    AccountModel acc = auth.customerLogin(bank.getAllAccounts(), accNumber, loginPin);

                    if (acc != null) {
                        System.out.println(ColorsUI.GREEN + "Login successful!" + ColorsUI.RESET);
                        CustomerMenuUI.show(bank, acc);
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

        System.out.println(ColorsUI.MAGENTA + "Exiting system. Goodbye!" + ColorsUI.RESET);
    }
}
