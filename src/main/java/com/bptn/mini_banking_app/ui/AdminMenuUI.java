package com.bptn.mini_banking_app.ui;

import java.util.List;
import java.util.Scanner;
import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.service.BankService;

public class AdminMenuUI {

    public static void show(BankService bank) {
        boolean running = true;
        Scanner scanner = new Scanner(System.in);

        while (running) {
            System.out.println(ColorsUI.BLUE + "\n===== ADMIN MENU =====" + ColorsUI.RESET);
            System.out.println(ColorsUI.CYAN + "1. Create Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Search Accounts");
            System.out.println("4. Show Balance Graph");
            System.out.println("5. Logout" + ColorsUI.RESET);
            System.out.print(ColorsUI.YELLOW + "Choose option: " + ColorsUI.RESET);

            int choice;
            
            try {
            	choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(ColorsUI.RED + "Invalid input. Try again." + ColorsUI.RESET);
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter owner name: ");
                    String owner = scanner.nextLine();
                    System.out.print("Set PIN: ");
                    String pin = scanner.nextLine();
                    AccountModel account = bank.createAccount(owner, pin);
                    System.out.println(ColorsUI.GREEN + "Account created! ID: " + account.getAccountNumber() + ColorsUI.RESET);
                    break;
                case 2:
                    TableUI.printAccounts(bank.getAllAccounts());
                    break;
                case 3:
                    System.out.print("Search by name: ");
                    String name = scanner.nextLine();
                    List<AccountModel> result = bank.findByName(name);
                    TableUI.printAccounts(result);
                    break;
                case 4:
                    GraphUI.printBalanceGraph(bank.getAllAccounts());
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println(ColorsUI.RED + "Invalid choice!" + ColorsUI.RESET);
            }
        }
    }
}
