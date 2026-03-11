import java.util.Scanner;

public class EmpMenu {
 public static void main (String args []) {
	 Scanner sc =new Scanner(System.in);
	 Employee emp=new Employee();
	int choice;
	
	do {
		System.out.println("Enter the choice ");
		System.out.println("1.accept");
		System.out.println("2.display");
		System.out.println("3.increment of salary");
		System.out.println("4.exit");
		choice=sc.nextInt();
		switch(choice) {
		case 1:
	   emp.accept();
			break;
		case 2:
			emp.display();
			break;
		case 3:
			emp.incrementSal();
			break;
		case 4:
			System.out.println("Exiting code");
			break;
			default:
				System.out.println("Invalid Choice please enter from only 1 to 4 numbers");
	}
	}while(choice!=4);
		sc.close();
		
	
	}}
