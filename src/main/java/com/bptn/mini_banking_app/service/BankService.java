package com.bptn.mini_banking_app.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.model.TransactionModel;
import com.bptn.mini_banking_app.ui.ColorsUI;
import com.bptn.mini_banking_app.util.InputValidationHelperUtil;
import com.bptn.mini_banking_app.util.TransactionType;

import java.util.Scanner;

public class BankService {
	
	private AccountModel myAccount;
	private Map<String, AccountModel> accountModels = new HashMap<>();
    private Map<Integer, String> bankNames = new HashMap<>();
    private Map<String, String> bankPrefixes = new HashMap<>();

    public BankService(AccountModel myAccount) {
        this.myAccount = myAccount; 
        
        // Bank menu
        bankNames.put(1, "CIBC");
        bankNames.put(2, "TD");
        bankNames.put(3, "BMO");
        
        // Bank prefixes
        bankPrefixes.put("CIBC", "610");
        bankPrefixes.put("TD", "512");
        bankPrefixes.put("BMO", "314");
        
        // Add personal Account
        accountModels.put(myAccount.getAccountNumber(), myAccount); 
    }
    
    /**
     * ADD MOCK ACCOUNTS
     * @param 
     * @return account
     */
    public void mockAccounts(AccountModel account) {
    	accountModels.put(account.getAccountNumber(), account);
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
    public void transfer(Scanner scanner) {
        // Enter amount
        System.out.print("Enter transfer amount: ");
        double amountToTransfer = InputValidationHelperUtil.getValidDouble(scanner, "Enter amount to transfer: ");

        // Enter account number
        System.out.print("Enter recipient account number: ");
        String recipientAccountNumber = scanner.nextLine();
        
        // Check if user is trying to transfer to their own account
        if (recipientAccountNumber.equals(myAccount.getAccountNumber())) {
            System.out.println(ColorsUI.RED + "You cannot transfer to your own account!" + ColorsUI.RESET);
            return;
        }

        // Select bank
        String bankName = selectBank(scanner);
        if (bankName == null) return;

        // Validate account number
        if (!validateAccountNumber(recipientAccountNumber, bankName)) {
            return;
        }
        
        // find recipient
        AccountModel toAccount = accountModels.get(recipientAccountNumber);
        if (toAccount == null) {
            System.out.println(ColorsUI.RED + "Account not found!" + ColorsUI.RESET);
            return;
        }

        // Show beneficiary name
        System.out.println(ColorsUI.MAGENTA + "Recipient: " + toAccount.getOwner() + ColorsUI.RESET);
        
        // Confirm transfer
        System.out.print("Proceed with transfer? (Y/N): ");
        String confirm = scanner.nextLine();
        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println("Transfer cancelled.");
            return;
        }

        // Process transfer
        if (transfer(myAccount, toAccount, amountToTransfer)) {
            System.out.println(ColorsUI.GREEN + "Transfer of $" + amountToTransfer + " to " + toAccount.getOwner() + " successful!" + ColorsUI.RESET);
        } else {
            System.out.println(ColorsUI.RED + "Transfer failed!" + ColorsUI.RESET);
        }
    }
    
    // Transfer logic
    public boolean transfer(AccountModel transferFrom, AccountModel transferTo, double amount) {
        if (!transferFrom.withdraw(amount)) {
            transferFrom.recordFailedTransaction("TRANSFER TO " + transferTo.getOwner(), amount, "Insufficient funds");
            return false;
        }

        transferTo.externalTransfer(amount);
        transferFrom.getTransactions().add(new TransactionModel("TRANSFER TO " + transferTo.getOwner(), amount, TransactionType.TRANSFER));
        transferTo.getTransactions().add(new TransactionModel("TRANSFER FROM " + transferFrom.getOwner(), amount, TransactionType.TRANSFER));
        return true;
    }
    
    /**
     * SELECT BANK
     * @param scanner input
     * @return bank
     */
    public String selectBank(Scanner scanner) {
        System.out.println("Select Bank:");

        for (Map.Entry<Integer, String> entry : bankNames.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue());
        }

        System.out.println("Enter choice: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (!bankNames.containsKey(choice)) {
            System.out.println(ColorsUI.RED + "Invalid bank selection!" + ColorsUI.RESET);
            return null;
        }

        return bankNames.get(choice);
    }
    
    /**
     * VALIDATE ACCOUNT NUMBER
     * @param accountNumber, bankName
     * @return boolean
     */
    public boolean validateAccountNumber(String accountNumber, String bankName) {
        // Check length
        if (accountNumber.length() != 10) {
            System.out.println(ColorsUI.RED + "Account number must be exactly 10 digits!" + ColorsUI.RESET);
            return false;
        }

        // Check digits only
        if (!accountNumber.matches("\\d+")) {
            System.out.println(ColorsUI.RED + "Account number must contain only digits!" + ColorsUI.RESET);
            return false;
        }

        // Check prefix
        String requiredPrefix = bankPrefixes.get(bankName);
        if (!accountNumber.startsWith(requiredPrefix)) {
            System.out.println(ColorsUI.RED + "Invalid account number for " + bankName + 
                    ". Must start with " + requiredPrefix + ColorsUI.RESET);
            return false;
        }
        return true;
    }

}
