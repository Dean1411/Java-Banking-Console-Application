package com.java_console_bank_app.banking_app;

public class BankingApp {

    public static void main(String[] args) {

        // Create bank
        Bank bank = new Bank();

        
        // CUSTOMER 1
        Account account1 = new Account(
                "202105",
                500.00
        );

        Customer customer1 = new Customer(
                account1,
                "Customer One",
                "Johannesburg",
                "0821234567",
                "one@example.com"
        );

        bank.addCustomer(customer1);

        // Customer 2
        Account account2 = new Account(
                "141186",
                50000.00
        );

        Customer customer2 = new Customer(
                account2,
                "Customer Two",
                "Ridgeway South",
                "0710189223",
                "two@example.com"
        );

        bank.addCustomer(customer2);


        // CUSTOMER INFORMATION
        System.out.println("\nCUSTOMER INFORMATION");
        System.out.println("============================");

        System.out.println(customer1);
        System.out.println();

        System.out.println(customer2);


        // CUSTOMER 1 BANKING OPERATIONS
        System.out.println("\nBANKING OPERATIONS - CUSTOMER 1");
        System.out.println("============================");

        account1.deposit(200);
        account1.withdraw(100);

        System.out.println(
                "\nCurrent Balance: R" +
                account1.getBalance()
        );


        // CUSTOMER 1 TRANSACTION HISTORY
        System.out.println(
                "\nTRANSACTION HISTORY - ACCOUNT " +
                account1.getAccountNumber()
        );

        System.out.println("============================");

        account1.transactionHistory();

        // CUSTOMER 2 BANKING OPERATIONS
        System.out.println("\nBANKING OPERATIONS - CUSTOMER 2");
        System.out.println("============================");

        account2.deposit(4000);
        account2.withdraw(1500);

        System.out.println(
                "\nCurrent Balance: R" +
                account2.getBalance()
        );


        // CUSTOMER 2 TRANSACTION HISTORY
        System.out.println(
                "\nTRANSACTION HISTORY - ACCOUNT " +
                account2.getAccountNumber()
        );

        System.out.println("============================");

        account2.transactionHistory();


        // ALL BANK CUSTOMERS
        System.out.println("\nALL BANK CUSTOMERS");
        System.out.println("============================");

        bank.displayCustomers();

        // SEARCH CUSTOMER
        System.out.println("\nCUSTOMER SEARCH");
        System.out.println("============================");

        Customer searchCustomer =
                bank.searchCustomer("Customer Two");

        if (searchCustomer != null) {
            System.out.println(searchCustomer);
        }
    }
}

