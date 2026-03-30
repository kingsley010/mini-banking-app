package com.bptn.mini_banking_app.model;

import java.util.ArrayList;
import java.util.List;

public class Account {

    private int id;
    private String owner;
    private double balance;

    private List<Transaction> transactions = new ArrayList<>();

    public Account(int id, String owner) {
        this.id = id;
        this.owner = owner;
        this.balance = 0;
    }

    public int getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
        	return false;
        };
        
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount));
        return true;
    }

    public void recordFailedTransaction(String type, double amount, String reason) {
        transactions.add(new Transaction(type + " FAILED (" + reason + ")", amount));
    }
}
