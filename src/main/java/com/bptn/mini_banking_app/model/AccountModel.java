package com.bptn.mini_banking_app.model;

import java.util.ArrayList;
import java.util.List;

import com.bptn.mini_banking_app.ui.ColorsUI;

public class AccountModel {

    private String accountNumber;
    private String owner;
    private double balance;
    private List<TransactionModel> transactionModels = new ArrayList<>();

    public AccountModel(String accountNumber, String owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public List<TransactionModel> getTransactions() {
        return transactionModels;
    }

    public void personalDeposit(double amount) {
    	if (amount <= 0) {
    		System.out.println(ColorsUI.RED + "Invalid!, please use a valid amount" + ColorsUI.RESET);
    	}
        balance += amount;
        transactionModels.add(new TransactionModel("DEPOSIT", amount));
    }

    public void externalTransfer(double amount) {
    	if (amount <= 0) {
    		System.out.println(ColorsUI.RED + "Invalid!, please use a valid amount to transfer" + ColorsUI.RESET);
    	}
        transactionModels.add(new TransactionModel("TRANSFER", amount));
    }
    
    public boolean withdraw(double amount) {
        if (amount > balance) {
        	return false;
        };
        
        balance -= amount;
        transactionModels.add(new TransactionModel("WITHDRAW", amount));
        return true;
    }

    public void recordFailedTransaction(String type, double amount, String reason) {
        transactionModels.add(new TransactionModel(type + " FAILED (" + reason + ")", amount));
    }
}
