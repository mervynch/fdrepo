package com.fileobject;

import java.io.Serializable;

public class Employee implements Serializable{
private int id;
private String name;
private int Salary;
private transient double sal;
public Employee(int id, String name, int salary) {
	super();
	this.id = id;
	this.name = name;
	Salary = salary;
}
public Employee() {
}
public int getSalary() {
	return Salary;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public void setSalary(int salary) {
	Salary = salary;
}
@Override
public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", Salary=" + Salary + "]";
}

}
