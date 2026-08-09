package com.java_console_bank_app.banking_app;

import java.util.ArrayList;
import java.util.List;

public class Bank {
	
	private List<Customer> customers = new ArrayList<Customer>();
	
	public Bank() {
		
	}
	
	public void addCustomer(Customer customer) {
		
		if(customer == null) {
			System.out.println("Invalid Customer");
			return;
		}
		
		customers.add(customer);
		
		System.out.println("Customer: " 
				+ customer.getFullName()
				+ " successfully added.");
		
	}
	
	public Customer searchCustomer(String name) {
		
		if(customers.isEmpty()) {
			System.out.println("Customer not found.");
			return null;
		}
		
		for(Customer customer: customers) {
			
			if(customer.getFullName().equalsIgnoreCase(name)) {
				return customer;
			}
		}
		return null;
	}
	
	public void displayCustomers() {

        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer customer : customers) {

            System.out.println("----------------------------");
            System.out.println(customer);
        }

        System.out.println("----------------------------");
    }

}
