package com.mycollection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Scanner;

public class TestEmployee1 {
	private int empid;
	private String name;
	private double salary;
	
	static int counter = 0;
	
	public TestEmployee1(){
		empid = 0;
		name = "null";
		salary = 0.0;
	}
	
	TestEmployee1( String name, double salary){
		empid = ++counter;
		this.name = name;
		this.salary = salary;
	}
	TestEmployee1(int empid, String name, double salary){
		this.empid =empid;
		this.name = name;
		this.salary = salary;
	}

	
	public void acceptData( Scanner read ) {
		empid = ++counter;
		
		System.out.println("Enter Employee Name: ");
		read.nextLine();
		name = read.nextLine();
		
		System.out.println("Enter Employee Salary: ");
		salary = read.nextDouble();

	}
	@Override
	public String toString() {
	    return empid + " " + name + " " + salary;
	}
	
 void displayData() {
		System.out.println();
		System.out.println("Employee Id: " + empid);
		System.out.println("Employee Name: " + name);
		System.out.println("Employee Salary: " + salary);
	
	}


	public static void main(String []args) {
	ArrayList<TestEmployee1> emplist=new ArrayList<TestEmployee1>();
	emplist.add(new TestEmployee1("Adi",200000.0));
	emplist.add(new TestEmployee1("Tag",200000.0));
	emplist.add(new TestEmployee1("Kaushik",200000.0));
	emplist.add(new TestEmployee1("Karthik",200000.0));
	emplist.add(new TestEmployee1("Kushi",200000.0));
	
	System.out.println("using for each");
	for(TestEmployee1 strObj : emplist) {
		System.out.print(strObj);
	}
	System.out.println("using iterator");
	Iterator<TestEmployee1> it=emplist.iterator();
	while (it.hasNext()) {
		System.out.println(it.next());
		
	}	
	System.out.println("using List iterator");
	ListIterator<TestEmployee1> listit =emplist.listIterator();
	while (listit.hasNext()) {
		System.out.println(listit.next());
	}
	while (listit.hasPrevious()) {
		System.out.println(listit.previous());
	}
}
	}








