package com.bptn.mini_banking_app.ui;

import java.util.Collection;
import com.bptn.mini_banking_app.model.AccountModel;

public class GraphUI {

    public static void printBalanceGraph(Collection<AccountModel> accounts) {
        System.out.println(ColorsUI.BOLD + "\nACCOUNT BALANCE GRAPH\n" + ColorsUI.RESET);

        for (AccountModel acc : accounts) {
            int bars = (int) (acc.getBalance() / 100);
            System.out.printf(ColorsUI.CYAN + "%-10s " + ColorsUI.RESET, acc.getOwner());
            for (int i = 0; i < bars; i++) System.out.print(ColorsUI.GREEN + "█" + ColorsUI.RESET);
            System.out.printf(" %.2f\n", acc.getBalance());
        }
    }
}
