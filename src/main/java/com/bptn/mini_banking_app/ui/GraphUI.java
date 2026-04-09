package com.bptn.mini_banking_app.ui;

import java.util.Collection;
import com.bptn.mini_banking_app.model.AccountModel;

public class GraphUI {

    public static void printBalanceGraph(Collection<AccountModel> accounts) {
        System.out.println(ColorsUI.BOLD + "\nACCOUNT BALANCE GRAPH\n" + ColorsUI.RESET);
        
        // Find the maximum balance to scale bars
        double maxBalance = accounts.stream()
                .mapToDouble(AccountModel::getBalance)
                .max()
                .orElse(1); 

        int maxBarLength = 50; 

        for (AccountModel acc : accounts) {
            // Scale the number of bars proportionally
            int bars = (int) ((acc.getBalance() / maxBalance) * maxBarLength);

            System.out.printf(ColorsUI.CYAN + "%-10s " + ColorsUI.RESET, acc.getOwner());
            for (int i = 0; i < bars; i++) {
            	System.out.print(ColorsUI.GREEN + "==" + ColorsUI.RESET);
            }
            System.out.printf(" %.2f\n", acc.getBalance());
        }
    }
}
