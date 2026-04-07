package com.bptn.mini_banking_app.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import com.bptn.mini_banking_app.model.AccountModel;
import com.bptn.mini_banking_app.model.TransactionModel;
import com.bptn.mini_banking_app.ui.ColorsUI;
import com.bptn.mini_banking_app.util.InputValidationHelperUtil;
import com.bptn.mini_banking_app.util.TransactionType;
import java.util.Scanner;

public class BankService {

    private static final String PREFIX_NUMBER = "610";
    private static final String TRANSFER_SUCCESS = "SUCCESS";
    private Map<String, AccountModel> accountModels = new HashMap<>();
    private Map<Integer, String> bankNames = new HashMap<>();
    private Map<String, String> bankPrefixes = new HashMap<>();
    private Map<String, AccountModel> beneficiaryAccounts = new HashMap<>();

    public BankService() {
        // Bank menu
        bankNames.put(1, "CIBC");
        bankNames.put(2, "TD");
        bankNames.put(3, "BMO");

        // Bank prefixes
        bankPrefixes.put("CIBC", "610");
        bankPrefixes.put("TD", "512");
        bankPrefixes.put("BMO", "314");
    }

    /**
     * ADD MOCK ACCOUNTS
     * @param accountNumber, bankName
     * @return boolean
     */
    public void mockAccounts(AccountModel account) {
    	beneficiaryAccounts.put(account.getAccountNumber(), account);
    }

    /**
     * CREATE ACCOUNT
     * @param owner, string
     * @return AccountModel
     */
    public AccountModel createAccount(String owner, String pin) {

        String accountNumber;
        do {
            String prefix = PREFIX_NUMBER;
            int randomNum = (int)(Math.random() * 1_000_0000);
            String randomDigits = String.format("%07d", randomNum);
            accountNumber = prefix + randomDigits;
        } while (accountModels.containsKey(accountNumber));

        AccountModel account = new AccountModel(accountNumber, owner, pin);
        accountModels.put(accountNumber, account);

        return account;
    }

    /**
     * FINDBYID
     * @param accountNumber
     * @return AccountModel
     */
    public AccountModel findById(String accountNumber) {
        return accountModels.get(accountNumber);
    }

    /**
     * FINDBYNAME
     * @param name
     * @return List<AccountModel>
     * 
     */
    public List<AccountModel> findByName(String name) {
        List<AccountModel> result = new ArrayList<>();
        for (AccountModel account : accountModels.values()) {
            if (account.getOwner().toLowerCase().contains(name.toLowerCase())) result.add(account);
        }
        return result;
    }

    /**
     * GET ACCOUNT
     * @param accountNumber
     * @return AccountModel
     */
    public AccountModel getAccount(String accountNumber) {
        return accountModels.get(accountNumber);
    }

    /**
     * GET ALL ACCOUNTS
     * @param 
     * @return Collection<AccountModel>
     */
    public Collection<AccountModel> getAllAccounts() {
        return accountModels.values();
    }

    /**
     * TRANSFER (uses logged-in user)
     * @param fromAccount, scanner
     * @return void
     */
    public void transfer(AccountModel fromAccount, Scanner scanner) {

        System.out.print("Enter transfer amount: ");
        double amountToTransfer = InputValidationHelperUtil.getValidDouble(scanner, "Enter amount to transfer: ");

        System.out.print("Enter recipient account number: ");
        String recipientAccountNumber = scanner.nextLine();

        if (recipientAccountNumber.equals(fromAccount.getAccountNumber())) {
            System.out.println(ColorsUI.RED + "You cannot transfer to your own account!" + ColorsUI.RESET);
            return;
        }

        String bankName = selectBank(scanner);
        if (bankName == null) return;

        if (!validateAccountNumber(recipientAccountNumber, bankName)) {
            return;
        }

        AccountModel toAccount = accountModels.get(recipientAccountNumber);
        if (toAccount == null) {
        	toAccount = beneficiaryAccounts.get(recipientAccountNumber);
        }

        System.out.println(ColorsUI.MAGENTA + "Recipient: " + toAccount.getOwner() + ColorsUI.RESET);

        System.out.print("Proceed with transfer? (Y/N): ");
        String confirm = scanner.nextLine();
        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println("Transfer cancelled.");
            return;
        }

        String result = transfer(fromAccount, toAccount, amountToTransfer);
        if (result.equals(TRANSFER_SUCCESS)) {
            System.out.println(ColorsUI.GREEN + "Transfer of $" + amountToTransfer + " to " + toAccount.getOwner() + " successful!" + ColorsUI.RESET);
        } else {
        	System.out.println(ColorsUI.RED + result + ColorsUI.RESET);
        }
    }

    /**
     * TRANSFER LOGIC
     */
    public String transfer(AccountModel transferFrom, AccountModel transferTo, double amount) {
        if (!transferFrom.withdraw(amount)) {
            transferFrom.recordFailedTransaction("TRANSFER TO " + transferTo.getOwner(), amount, "Insufficient funds");
            return "Insufficient funds!";
        }

        transferTo.externalTransfer(amount);
        transferFrom.getTransactions().add(new TransactionModel("TRANSFER TO " + transferTo.getOwner(), amount, TransactionType.TRANSFER));
        transferTo.getTransactions().add(new TransactionModel("TRANSFER FROM " + transferFrom.getOwner(), amount, TransactionType.TRANSFER));
        return "SUCCESS";
    }

    /**
     * SELECT BANK
     */
    public String selectBank(Scanner scanner) {
        System.out.println("Select Bank:");

        for (Map.Entry<Integer, String> entry : bankNames.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue());
        }

        System.out.print("Enter choice: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (!bankNames.containsKey(choice)) {
            System.out.println(ColorsUI.RED + "Invalid bank selection!" + ColorsUI.RESET);
            return null;
        }

        return bankNames.get(choice);
    }

    /**
     * VALIDATE ACCOUNT NUMBER
     */
    public boolean validateAccountNumber(String accountNumber, String bankName) {

        if (accountNumber.length() != 10) {
            System.out.println(ColorsUI.RED + "Account number must be exactly 10 digits!" + ColorsUI.RESET);
            return false;
        }

        if (!accountNumber.matches("\\d+")) {
            System.out.println(ColorsUI.RED + "Account number must contain only digits!" + ColorsUI.RESET);
            return false;
        }

        String requiredPrefix = bankPrefixes.get(bankName);
        if (!accountNumber.startsWith(requiredPrefix)) {
            System.out.println(ColorsUI.RED + "Invalid account number for " + bankName +
                    ". Must start with " + requiredPrefix + ColorsUI.RESET);
            return false;
        }

        return true;
    }
}
