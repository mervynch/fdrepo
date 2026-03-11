package com.fileobject;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestStudent {
public static void main(String [] args){
	Student s1=new Student(1,"adi","math",90.0);
	Student s2=new Student(2,"tag","computer",80.0);
	Student s3=new Student(3,"kaushik","Python",100.0);
	Student s4=new Student(4,"karthik","Java",95.0);
	Student s5=new Student(5,"vishnu","C+",94.0);
	try {
		FileOutputStream f1=new FileOutputStream("student.txt");
		ObjectOutputStream out=new ObjectOutputStream(f1);
		out.writeObject(s1);
		out.writeObject(s2);
		out.writeObject(s3);
		out.writeObject(s4);
		out.writeObject(s5);
		
		
		f1.close();
		
		
		
		FileInputStream in=new  FileInputStream("student.txt");
		ObjectInputStream ot=new ObjectInputStream(in);
		Student stu =new Student();
		System.out.println("Data read Successfully");
		for (int i =0;i<5;i++) {
		stu=(Student) ot.readObject();
		System.out.println(stu);
		}
		ot.close();
		
		
	} catch (FileNotFoundException e) {
		
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
