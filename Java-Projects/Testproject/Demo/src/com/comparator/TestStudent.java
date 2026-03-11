package com.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class TestStudent {
	public static void main(String [] args) {
		 List<Student> studentList =new ArrayList<>();
		 studentList.add(new Student(101,"Ram",20));
		 studentList.add(new Student(102,"Viji",19));
		 studentList.add(new Student(103,"Vijay",22));
		 studentList.add(new Student(104,"Vishnu",23));
		 System.out.println(studentList);
		 Collections.sort(studentList,new Agecom());
		 System.out.println(studentList);
		 Collections.sort(studentList,new Namecom());
		 System.out.println(studentList);
}
}
