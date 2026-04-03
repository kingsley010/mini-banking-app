package com.bptn.mini_banking_app.ui;

import java.util.Scanner;

import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.model.TransactionModel;
import com.bptn.mini_banking_app.service.BankService;
import com.bptn.mini_banking_app.util.InputValidationHelperUtil;

public class CustomerMenuUI {

    public static void show(BankService bank, AccountModel accountModel) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println(ColorsUI.BLUE + "\n=== CUSTOMER MENU ===" + ColorsUI.RESET);
            System.out.println(ColorsUI.CYAN + "1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Logout" + ColorsUI.RESET);
            System.out.print(ColorsUI.YELLOW + "Choose option: " + ColorsUI.RESET);

            int choice;
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(ColorsUI.RED + 
                    "Invalid input! Please enter a number from the list." + ColorsUI.RESET);
                continue; 
            }

            switch (choice) {
                case 1:
                    System.out.println(ColorsUI.GREEN + "Balance: " + accountModel.getBalance() + ColorsUI.RESET);
                    break;
                case 2:
                	double deposit = InputValidationHelperUtil.getValidDouble(scanner, "Enter deposit amount: ");
                    accountModel.personalDeposit(deposit);
                    System.out.println(ColorsUI.BLUE + "Deposit successful!" + ColorsUI.RESET);
                    break;
                case 3:
                    double withdrawAmount = InputValidationHelperUtil.getValidDouble(scanner, "Enter withdrawal amount: ");

                    if (accountModel.withdraw(withdrawAmount)) {
                        System.out.println(ColorsUI.YELLOW + "Withdrawal successful!" + ColorsUI.RESET);
                    } else {
                        System.out.println(ColorsUI.RED + "Insufficient funds!" + ColorsUI.RESET);
                        accountModel.recordFailedTransaction("WITHDRAW", withdrawAmount, "Insufficient funds");
                    }
                    break;
                case 4:
                    System.out.print("Enter recipient Account ID: ");
                    int transferTo = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter amount: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    if (bank.transfer(transferTo, amount))
                        System.out.println(ColorsUI.GREEN + "Transfer successful!" + ColorsUI.RESET);
                    else
                        System.out.println(ColorsUI.RED + "Transfer failed!" + ColorsUI.RESET);
                    break;
                case 5:
                	System.out.println(ColorsUI.MAGENTA + "=== TRANSACTIONS ===" + ColorsUI.RESET);
                    for (TransactionModel transaction : accountModel.getTransactions()) {
                        String type = transaction.getType();
                        String color;
                        if (type.contains("FAILED")) color = ColorsUI.RED;
                        if (type.startsWith("WITHDRAW")) color = ColorsUI.YELLOW;
                        if (type.startsWith("TRANSFER")) color = ColorsUI.GREEN;
                        else if (type.startsWith("DEPOSIT")) color = ColorsUI.BLUE;
                        else color = ColorsUI.RESET;

                        System.out.printf(color + "%s | %s | %.2f\n" + ColorsUI.RESET,
                                transaction.getTimestamp(), transaction.getType(), transaction.getAmount());
                    }
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println(ColorsUI.RED + "Invalid choice!. Please choose a valid number from the list" + ColorsUI.RESET);
            }
        }
    }
}
