package com.exception;

public class Testexception {
	public static void main(String [] args) {
		
try {
	int a=2/10;
	String b = null;
	System.out.println(b.length());
}
catch(ArithmeticException e){
	System.out.println("Denominator should be not be zero");
}
catch(NullPointerException b){
	System.out.println("String length connot be null");
}

	catch(Exception e) {
	System.out.println("Somthing went worng");
}
	}
}
