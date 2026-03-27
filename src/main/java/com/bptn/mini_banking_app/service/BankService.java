package com.bptn.mini_banking_app.service;

public class BankService {
	
	private Map<Integer, Account> accounts = new HashMap<>();
    private int nextId = 1;

    public Account createAccount(String owner) {

        Account acc = new Account(nextId++, owner);
        accounts.put(acc.getId(), acc);

        return acc;
    }

    public Account getAccount(int id) {
        return accounts.get(id);
    }

}
