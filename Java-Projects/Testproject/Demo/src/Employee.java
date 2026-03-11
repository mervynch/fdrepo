import java.util.Scanner;

 class Employee {
	
		private   String ename ;
		private int empid;
		 private     double sal;
		 private static int counter = 100;
		
		
	

	




	public Employee(String ename, double sal) {
		 this.ename=ename;
		 this.empid=++counter;
		 this.sal=sal;
	System.out.println("Default parameter constructor");
	}









	public Employee() {
		
	}









	public void accept() {
			   Scanner sc = new Scanner(System.in);
			   System.out.print("Enter the Name ");
			   ename=sc.nextLine();
//					  System.out.print("Enter the id ");
//			   empid=sc.nextInt();
			   
			  System.out.print("Enter the salary ");
			  sal=sc.nextDouble();
		   }
	public void display() {
		     System.out.println("Hi Welcome " +ename +" your id is " +empid +"and salary is "+sal);
	}

public void incrementSal() {
	sal+=sal+(sal*0.2);
	System.out.println("Salary incremented by 2 % now your sal is "+sal);
	
}
public double getSalary() {
	return sal;
}
}
 
 




