package com.fileobject;


	import java.io.FileWriter;
	import java.io.IOException;
	import java.time.LocalDateTime;
	import java.time.format.DateTimeFormatter;
	import java.util.Scanner;

	class Bank {

	    private String accountNumber;
	    private String accountHolderName;
	    private double balance;

	    public Bank(String accountNumber, String accountHolderName, double balance) {
	        this.accountNumber = accountNumber;
	        this.accountHolderName = accountHolderName;
	        this.balance = balance;
	    }

	    public void deposit(double amount) {
	        balance += amount;
	    }

	    public void withdraw(double amount) {
	        if (amount <= balance) {
	            balance -= amount;
	        } else {
	            System.out.println("Insufficient Balance!");
	        }
	    }

	    public void saveTransactionToFile(String transactionType, double amount) {

	        // Get current date and time
	        LocalDateTime now = LocalDateTime.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
	        String formattedDateTime = now.format(formatter);

	        // try-with-resources
	        try (FileWriter writer = new FileWriter("transactions.txt", true)) {

	            writer.write("Account Number: " + accountNumber + "\n");
	            writer.write("Account Holder: " + accountHolderName + "\n");
	            writer.write("Transaction Type: " + transactionType + "\n");
	            writer.write("Amount: " + amount + "\n");
	            writer.write("Balance After Transaction: " + balance + "\n");
	            writer.write("Date & Time: " + formattedDateTime + "\n");
	            writer.write("-----------------------------------\n");

	            System.out.println("Transaction saved successfully!");

	        } catch (IOException e) {
	            System.out.println("Error writing to file: " + e.getMessage());
	        }
	    }
	}

	
	     
	           