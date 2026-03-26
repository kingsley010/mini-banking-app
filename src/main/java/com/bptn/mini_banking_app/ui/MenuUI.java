package com.bptn.mini_banking_app.ui;

public class MenuUI {

    public static void showMainMenu() {

        System.out.println(Colors.CYAN);
        System.out.println("=================================");
        System.out.println("        MINI BANKING SYSTEM      ");
        System.out.println("=================================");
        System.out.println(Colors.RESET);

        System.out.println(Colors.YELLOW + "1. Create Account");
        System.out.println("2. View Accounts");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("6. Transaction History");
        System.out.println("7. Exit" + Colors.RESET);

        System.out.print(Colors.GREEN + "\nSelect option: " + Colors.RESET);
    }

}
