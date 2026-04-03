package com.bptn.mini_banking_app.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.bptn.mini_banking_app.ui.ColorsUI;
import com.bptn.mini_banking_app.util.TransactionType;

public class TransactionModel {

    private String description;
    private double amount;
    private TransactionType type;
    private String timestamp;

    public TransactionModel(String description, double amount, TransactionType type) {
        this.description = description;
        this.amount = amount;
        this.type = type;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String getType() {
    	return description;
    }
    
    public double getAmount() {
    	return amount;
    }
    
    public String getTimestamp() {
    	return timestamp;
    }
    
    @Override
    public String toString() {
        String colorCode = ColorsUI.RESET; 

        switch (type) {
            case CREDIT:
                colorCode = ColorsUI.GREEN; 
                break;
            case DEBIT:
                colorCode = ColorsUI.BLUE; 
                break;
            case TRANSFER:
                colorCode = ColorsUI.YELLOW; 
                break;
            case FAILED:
                colorCode = ColorsUI.RED;
                break;
        }

        return colorCode + timestamp + " | " + description + " | " + amount + ColorsUI.RESET;
    }
}
