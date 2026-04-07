package com.bptn.mini_banking_app.ui;

import java.util.Collection;

import com.bptn.mini_banking_app.model.AccountModel;

public class TableUI {

    public static void printAccounts(Collection<AccountModel> accounts) {
        System.out.println("\n+--------------+----------------+--------+");
        System.out.println("| Account No.  | Owner          | Balance|");
        System.out.println("+--------------+----------------+--------+");

        for (AccountModel acc : accounts) {
            System.out.printf("| %-12s | %-14s | %-6.2f |\n", acc.getAccountNumber(), acc.getOwner(), acc.getBalance());
        }

        System.out.println("+--------------+----------------+--------+");
    }
}
