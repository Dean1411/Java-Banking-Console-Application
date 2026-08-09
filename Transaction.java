package com.java_console_bank_app.banking_app;

import java.time.LocalDateTime;

public class Transaction {
	
	private int transactionId = 0;
	private String transactionType;
	private double amount;
	private LocalDateTime date = LocalDateTime.now();
	
	public Transaction() {
		
	}
	
	public Transaction(int transactionId, String transactionType, double amount
			,LocalDateTime date) {
		this.transactionId = transactionId;
		this.transactionType = transactionType;
		this.amount = amount;
		this.date = date;
	}
	
	@Override
	public String toString() {

        return "Transaction: " + transactionId +
                " | Type: " + transactionType +
                " | Amount: R" + amount +
                " | Date: " + date + 
                " |";
	}

}
