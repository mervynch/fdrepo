package com.fileobject;

import java.io.Serializable;

public class Student implements Serializable {
	private int rollno;
	private String name;
	private String classname;
	private double score;


@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + ", classname=" + classname + ", score=" + score + "]";
	}
public Student(int rollno, String name, String classname, double score) {
	super();
	this.rollno = rollno;
	this.name = name;
	this.classname = classname;
	this.score = score;
}
public Student() {
	// TODO Auto-generated constructor stub
}
public int getRollno() {
	return rollno;
}
public void setRollno(int rollno) {
	this.rollno = rollno;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getClassname() {
	return classname;
}
public void setClassname(String classname) {
	this.classname = classname;
}
public double getScore() {
	return score;
}
public void setScore(double score) {
	this.score = score;
}}
