package com.mycollection;

import java.util.ArrayList;
import java.util.LinkedList;

public class TestLinked {
 public static void main(String [] args) {
	 LinkedList<String> l1=new LinkedList<String>();
	 l1.add("A");
	 l1.add("B");
	 l1.add("c");
	 l1.add("C");
	
	 l1.remove(2);
	 System.out.println(l1);
 }
}
	
