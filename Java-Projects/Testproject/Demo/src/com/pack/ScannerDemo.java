package com.pack;

import java.util.Scanner;

public class ScannerDemo {
public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	String name =" ";
	int age=0;
	double salary=0.0;
	int choice;
	char answer='Y';
	
	do {
	
	
	
	System.out.println("Enter your choice");
System.out.println("1.Name");
System.out.println("2.Age");
System.out.println("3.Salary");
System.out.println("4.Dispaly");
System.out.println("5.Exit");

choice=sc.nextInt();
	switch(choice) {
case 1:
		
	 System.out.println("Enter you name: ");
	  name =sc.next();
	 break;
	 case 2:
	 System.out.println("Enter you age: ");
	 age=sc.nextInt();
	 break;
	 case 3:
	 System.out.println("Enter you salary:");
	 salary=sc.nextDouble();
	 break;
	 case 4:
		 System.out.println(name +age + salary);
		 break;
	 case 5:
		 System.out.println("Exiting program");
		 System.exit(0);

		 break;
		 default:
			 System.out.println("Invalid Choice ");
		}
		System.out.println("Do you want to continue (Yes/No)");
		answer=sc.next().charAt(0);
	
		}
		while(answer == 'Y' || answer =='y');
		sc.close();
	}
}

