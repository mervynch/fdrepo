
public class UseEmployee {
	public static void main (String args []) {
	Employee[] employees=new Employee[5];
	employees[0]=new Employee("alex",30000.0);
	employees[1]=new Employee("adi",40000.0);
	employees[2]=new Employee("tag",50000.0);
	employees[3]=new Employee("vivek",60000.0);
	employees[4]=new Employee("john",70000.0);
	double totalsalary=0.0;
	for (int i=0;i<employees.length;i++) {
		employees[i].display();
		totalsalary=totalsalary+employees[i].getSalary();
		
	}
	System.out.println("total salary"+totalsalary);
	}
}
  