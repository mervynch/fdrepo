package com.mycollection;

import java.util.HashSet;
import java.util.Set;

public class TestSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Set<String> nameSet = new HashSet<String>();
//		nameSet.add("Alex");
//		nameSet.add(null);
//		nameSet.add("Alex");
//		System.out.println(nameSet);
//		
//	}
		Set<TestEmployee1> nameSet = new HashSet<TestEmployee1>();;
		nameSet.add(new TestEmployee1("Vijay",30000.0));
		nameSet.add(new TestEmployee1("Vijay",70000.0));
		nameSet.add(new TestEmployee1("Arun",500000.0));
		nameSet.add(new TestEmployee1());
		System.out.println(nameSet);
	
	for(TestEmployee1 strObj : nameSet) {
		strObj.displayData();
	}

		

	}
}
