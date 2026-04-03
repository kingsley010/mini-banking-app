package com.bptn.mini_banking_app.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.model.TransactionModel;

public class BankService {
	
	private AccountModel myAccount;
	private Map<String, AccountModel> accountModels = new HashMap<>();
    private Map<Integer, String> bankNames = new HashMap<>();
    private Map<String, String> bankPrefixes = new HashMap<>();

    public BankService(AccountModel myAccount) {
        this.myAccount = myAccount; 
        bankNames.put(1, "CIBC");
        bankNames.put(2, "TD");
        bankNames.put(3, "BMO");
        bankPrefixes.put("CIBC", "610");
        bankPrefixes.put("TD", "512");
        bankPrefixes.put("BMO", "314");
        accountModels.put(myAccount.getAccountNumber(), myAccount); 
    }
	
    /**
     * CREATE ACCOUNT
     * @param owner
     * @return account
     */
    public AccountModel createAccount(String accountNumber, String owner) {

        AccountModel accountModel = new AccountModel(accountNumber, owner);
        accountModels.put(accountModel.getAccountNumber(), accountModel);

        return accountModel;
    }
    
    /**
     * FINDBYID
     * @param id
     * @return account
     */
    public AccountModel findById(String accountNumber) { 
    	return accountModels.get("accountNumber");
    }

    /**
     * GET ACCOUNT
     * @param id
     * @return accounts
     */
    public AccountModel getAccount(String accountNumber) {
        return accountModels.get("accountNumber");
    }
    
    /**
     * GET ALL ACCOUNTS
     * @param 
     * @return accounts
     */
    public Collection<AccountModel> getAllAccounts() {
    	return accountModels.values();
    }
    
    /**
     * TRANSFER
     * @param 
     * @return accounts
     */
    public boolean transfer(int transferToId, double amount) {
//        Account from = accounts.get(transferFrom);
    	AccountModel from = myAccount;
        System.out.println("AccountFrom: " + from.getAccountNumber());
        AccountModel to = accountModels.get("transferToId");
        System.out.println("TRANSFER TO: " + to);
        
        if (to == null) {
            to = new AccountModel("transferToId", "Beneficiary#"); 
            accountModels.put("transferToId", to); 
            System.out.println("\u001B[34mCreated new recipient account with ID " + transferToId + "\u001B[0m"); // blue text
        }

        // Attempt withdrawal
        if (!from.withdraw(amount)) {
            from.recordFailedTransaction("TRANSFER TO " + transferToId, amount, "Insufficient funds");
            return false;
        }
        
        to.externalTransfer(amount);
        from.getTransactions().add(new TransactionModel("TRANSFER FROM " + from.getAccountNumber(), amount));
        to.getTransactions().add(new TransactionModel("TRANSFER TO " + transferToId, amount));
        String beneficiary = "Henry";
        System.out.println("\u001B[32mTransfer of $" + amount + " to " + beneficiary + " successful!\u001B[0m"); 

        return true;
    }

}
