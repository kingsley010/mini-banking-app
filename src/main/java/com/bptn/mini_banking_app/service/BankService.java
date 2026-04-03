package com.bptn.mini_banking_app.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.model.TransactionModel;

public class BankService {
	
	private AccountModel myAccount;

    public BankService(AccountModel myAccount) {
        this.myAccount = myAccount; 
        accountModels.put(myAccount.getId(), myAccount); 
    }
	
	private Map<Integer, AccountModel> accountModels = new HashMap<>();
    private int nextId = 1;
    
    /**
     * @param owner
     * @return account
     */
    public AccountModel createAccount(String owner) {

        AccountModel accountModel = new AccountModel(nextId++, owner);
        accountModels.put(accountModel.getId(), accountModel);

        return accountModel;
    }
    
    /**
     * @param id
     * @return account
     */
    public AccountModel findById(int id) { 
    	return accountModels.get(id);
    }

    /**
     * @param id
     * @return accounts
     */
    public AccountModel getAccount(int id) {
        return accountModels.get(id);
    }
    
    /**
     * @param 
     * @return accounts
     */
    public Collection<AccountModel> getAllAccounts() {
    	return accountModels.values();
    }
    
    /**
     * @param 
     * @return accounts
     */
    public boolean transfer(int transferToId, double amount) {
//        Account from = accounts.get(transferFrom);
    	AccountModel from = myAccount;
        System.out.println("AccountFrom: " + from.getId());
        AccountModel to = accountModels.get(transferToId);
        System.out.println("TRANSFER TO: " + to);
        
        if (to == null) {
            to = new AccountModel(transferToId, "Beneficiary#"); 
            accountModels.put(transferToId, to); 
            System.out.println("\u001B[34mCreated new recipient account with ID " + transferToId + "\u001B[0m"); // blue text
        }

        // Attempt withdrawal
        if (!from.withdraw(amount)) {
            from.recordFailedTransaction("TRANSFER TO " + transferToId, amount, "Insufficient funds");
            return false;
        }
        
        to.externalTransfer(amount);
        from.getTransactions().add(new TransactionModel("TRANSFER FROM " + from.getId(), amount));
        to.getTransactions().add(new TransactionModel("TRANSFER TO " + transferToId, amount));
        String beneficiary = "Henry";
        System.out.println("\u001B[32mTransfer of $" + amount + " to " + beneficiary + " successful!\u001B[0m"); 

        return true;
    }

}
