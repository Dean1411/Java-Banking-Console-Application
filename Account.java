package com.java_console_bank_app.banking_app;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Account {
	
	private String accountNumber;
	private double balance =0.00;
	private int transactionId = 0;	
	
	private List<Transaction> transactions = new ArrayList<Transaction>();
		
	
	public Account() {
		
	}
	
	public Account(String account, double balance) {
		
		this.accountNumber = account;
		this.balance = balance;
	}
	
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(String account) {
        this.accountNumber = account ;
    }
	
	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double amount) {
		if(amount < 0) {
			System.out.println("Invalid amount.");
			return;
		}
		
		balance = amount;
	}
	
	public void deposit(double amount) {
		
		if(amount <= 0) {
			System.out.println("Please enter a valid amount.");
			return;
		}
		
		balance += amount;
		transactionId++;
		
		transactions.add(new Transaction(
				transactionId,
				"Deposit",
				amount, 
				LocalDateTime.now()));
		
		System.out.println("Deposited R" + amount + " into Account: " + getAccountNumber());
	}
	
	public void withdraw(double amount) {
		
		if(amount <= 0) {
			System.out.println("Please enter a valid amount greater then 0");
			return;
		}
		
		double withdrawalFee = amount * 0.20;
		double totalWithdrawal = amount + withdrawalFee;
		
		if(totalWithdrawal > balance) {
			System.out.println("Insuffacient Balance. Amount of R"+
		    amount +" is greater than available balance of R" + 
			balance);
			return;
		}
		
		balance -= totalWithdrawal;
		transactionId++;
		transactions.add(new Transaction(
				transactionId,
				"Withdraw",
				amount, 
				LocalDateTime.now()));
		
		System.out.println("Withdrew R" + amount + " from Account: " + getAccountNumber());
	}
	
	public void transactionHistory() {
		for(Transaction transaction: transactions) {
			System.out.println(transaction);
		}
	}	
	
	@Override
	public String toString() {
		return "\nAccount Number: " + getAccountNumber() +
				"\nBalance: R" + balance;
	}

}
