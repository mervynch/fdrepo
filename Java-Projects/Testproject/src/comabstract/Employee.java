package comabstract;

abstract public class Employee {
	protected int empId;
	protected String name;
	protected double basicsalary;
	public Employee(int empId,String name,double basicsalary) {
		super();
		this.empId=empId;
		this.name=name;
		this.basicsalary=basicsalary;
	
	}
	public abstract double calaculateSalary();
	
	
	
	
	//it is non abstarct method
	public void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicsalary);
    }

}
