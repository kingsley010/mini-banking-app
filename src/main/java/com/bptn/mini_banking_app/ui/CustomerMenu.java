package com.bptn.mini_banking_app.ui;

import java.util.Scanner;

import com.bptn.mini_banking_app.model.Account;
import com.bptn.mini_banking_app.service.BankService;
import com.bptn.mini_banking_app.util.InputValidationHelper;

public class CustomerMenu {

    public static void show(BankService bank, Account account) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println(Colors.BLUE + "\n=== CUSTOMER MENU ===" + Colors.RESET);
            System.out.println(Colors.CYAN + "1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Logout" + Colors.RESET);
            System.out.print(Colors.YELLOW + "Choose option: " + Colors.RESET);

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.println(Colors.GREEN + "Balance: " + account.getBalance() + Colors.RESET);
                    break;
                case 2:
                	double deposit = InputValidationHelper.getValidDouble(scanner, "Enter deposit amount: ");
                    account.deposit(deposit);
                    System.out.println(Colors.BLUE + "Deposit successful!" + Colors.RESET);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = Double.parseDouble(scanner.nextLine());
                    if (account.withdraw(withdrawAmount))
                        System.out.println(Colors.YELLOW + "Withdrawal successful!" + Colors.RESET);
                    else {
                        System.out.println(Colors.RED + "Insufficient funds!" + Colors.RESET);
                        account.recordFailedTransaction("WITHDRAW", withdrawAmount, "Insufficient funds");
                    }
                    break;
                case 4:
                    System.out.print("Enter recipient Account ID: ");
                    int toId = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter amount: ");
                    double amt = Double.parseDouble(scanner.nextLine());
                    break;

                case 5:
                    System.out.println(Colors.MAGENTA + "=== TRANSACTIONS ===" + Colors.RESET);
                    
                    break;

                case 6:
                    running = false;
                    break;

                default:
                    System.out.println(Colors.RED + "Invalid choice!" + Colors.RESET);
            }
        }
    }
}
