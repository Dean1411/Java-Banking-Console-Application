package com.java_console_bank_app.banking_app;

public class Customer {
	
	private Account account;
	private String fullName;
	private String address;
	private String cellNo;
	private String emailAddress;

	
	public Customer() {
	}
	
	public Customer(Account account,String fullName, String address,
			String cellNo, String email) {
		this.account = account;
		this.fullName = fullName;
		this.address = address;
		this.cellNo = cellNo;
		this.emailAddress = email;
	}
	
	public Account getAccountNumber() {
		return account;
	}
	
	public void setAccountNumber(Account account) {
		this.account = account;
	}
	
	public String getFullName() {
		return fullName;
	}
	
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	
	public String getAddress() {
		return address;
	}
	
	public void setAddress(String address) {
		this.address = address;
	}
	
	public String getCellNumber() {
		return cellNo;
	}
	
	public void setCellNumber(String cellNo) {
		this.cellNo = cellNo;
	}
	
	public String getEmailAddress() {
		return emailAddress;
	}
	
	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}
	
	@Override
	public String toString() {
		
		return "Account Number: " + account.getAccountNumber() +
				"\nFull Name: " + getFullName() +
				"\nAddress: " + getAddress() +
				"\nContact Number: " + getCellNumber() +
				"\nEmail Address: " + getEmailAddress();
	}
}
