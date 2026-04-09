package com.bptn.mini_banking_app.model;

import java.util.ArrayList;
import java.util.List;
import com.bptn.mini_banking_app.ui.ColorsUI;
import com.bptn.mini_banking_app.util.TransactionType;

public class AccountModel {

    private String accountNumber;
    private String owner;
    private String pin;
    private double balance;
    private List<TransactionModel> transactions = new ArrayList<>();

    public AccountModel(String accountNumber, String owner, String pin) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.pin = pin;
        this.balance = 250.00;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }
    
    public String getPin() {
    	return pin;
    }

    public double getBalance() {
        return balance;
    }

    public List<TransactionModel> getTransactions() {
        return transactions;
    }

    public void personalDeposit(double amount) {
    	if (amount <= 0) {
    		System.out.println(ColorsUI.RED + "Invalid!, please use a valid amount" + ColorsUI.RESET);
    		return;
    	}
        balance += amount;
        transactions.add(new TransactionModel("CREDIT", amount, TransactionType.CREDIT));
    }

    public void externalTransfer(double amount) {
    	if (amount <= 0) {
    		System.out.println(ColorsUI.RED + "Invalid!, please use a valid amount to transfer" + ColorsUI.RESET);
    		return;
    	}
        transactions.add(new TransactionModel("TRANSFER", amount, TransactionType.TRANSFER));
    }
    
    public boolean withdraw(double amount) {
        if (amount > balance) {
        	return false;
        };
        
        balance -= amount;
        transactions.add(new TransactionModel("DEBIT", amount, TransactionType.DEBIT));
        return true;
    }

    public void recordFailedTransaction(String type, double amount, String reason) {
        transactions.add(new TransactionModel(type + " FAILED (" + reason + ")", amount, TransactionType.FAILED));
    }
}
