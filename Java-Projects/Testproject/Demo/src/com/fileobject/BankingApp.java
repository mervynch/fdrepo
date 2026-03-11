package com.fileobject;

import java.util.Scanner;


	public class BankingApp {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter Account Number:");
	        String accNo = sc.nextLine();

	        System.out.println("Enter Account Holder Name:");
	        String name = sc.nextLine();
	        System.out.println("Enter Initial Balance:");
	        double balance = sc.nextDouble();

	        Bank account = new Bank(accNo, name, balance);

	        System.out.println("1. Deposit");
	        System.out.println("2. Withdraw");
	        int choice = sc.nextInt();

	        System.out.println("Enter Amount:");
	        double amount = sc.nextDouble();

	        if (choice == 1) {
	            account.deposit(amount);
	            account.saveTransactionToFile("Deposit", amount);
	        } else if (choice == 2) {
	            account.withdraw(amount);
	            account.saveTransactionToFile("Withdraw", amount);
	        } else {
	            System.out.println("Invalid Choice");
	        }

	        sc.close();
	    }
	
}


