package com.comparable;

public class Student implements Comparable <Student>{
int rollno;
String name;
int age;
Student(int rollno,String name,int age){
 this.rollno=rollno;
 this.name=name;
 this.age=age;
}
@Override 
public String toString() {
	return "Rollno : "+rollno+"Name :"+name+"Age :"+age;
}
public int compareTo(Student o) {
	if( this.age==o.age)
	return 0;
	else if(this.age>o.age)
		return 1; //reverse to interchange
	else return 1;
}

}
