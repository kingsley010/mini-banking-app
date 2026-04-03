package com.bptn.mini_banking_app.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionModel {

    private String type;
    private double amount;
    private String timestamp;

    public TransactionModel(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String getType() {
    	return type;
    }
    
    public double getAmount() {
    	return amount;
    }
    
    public String getTimestamp() {
    	return timestamp;
    }
}
