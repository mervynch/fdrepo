package com.mycollection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class TestArray {
	public static void main(String [] args) {
	ArrayList<String>  aList=new ArrayList<String>();
		aList.add("vishnu");
		aList.add("adi");
		aList.add("tag");
//		aList.add(4);
//		aList.get(2);
		
		System.out.println(aList.get(1));
		System.out.println(aList);
		for(String strObj : aList) {
			System.out.println(strObj);
		}
		//iterator -traverse the element
		Iterator<String> it=aList.iterator();
		while (it.hasNext()) {
			System.out.println(it.next());
		}	ListIterator<String> listit =aList.listIterator();
		while (listit.hasNext()) {
			System.out.println(listit.next());
		}
		while (listit.hasPrevious()) {
			System.out.println(listit.previous());
		}
	}
}


