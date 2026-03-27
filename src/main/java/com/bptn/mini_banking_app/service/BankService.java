package com.bptn.mini_banking_app.service;

import java.util.HashMap;
import java.util.Map;
import com.bptn.mini_banking_app.model.Account;

public class BankService {
	
	private Map<Integer, Account> accounts = new HashMap<>();
    private int nextId = 1;

    public Account createAccount(String owner) {

        Account account = new Account(nextId++, owner);
        accounts.put(account.getId(), account);

        return account;
    }

    public Account getAccount(int id) {
        return accounts.get(id);
    }

}
