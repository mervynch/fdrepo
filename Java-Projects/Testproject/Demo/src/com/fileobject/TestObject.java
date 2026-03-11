package com.fileobject;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestObject {
public static void main(String [] args) {
	Employee e1=new Employee(1,"adi",20000);
	try {
		FileOutputStream f1=new FileOutputStream("empdata.txt");
		ObjectOutputStream out=new ObjectOutputStream(f1);
	out.writeObject(e1);
	
	f1.close();
	
	
	FileInputStream in=new FileInputStream("empdata.txt");
	ObjectInputStream ot=new ObjectInputStream(in);
	Employee e2 =new Employee();
	e2=(Employee) ot.readObject();
	System.out.println("Object read is successfully"+e2);
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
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
