package com.dsqueues;

import java.util.LinkedList;
import java.util.Queue;

public class MyQueue {
public static void main (String []args) {
	Queue<Integer> MyQueue =new LinkedList<>();
	MyQueue.add(10);
	MyQueue.offer(20);
	MyQueue.offer(30);
	MyQueue.offer(40);
	MyQueue.offer(50);
	System.out.println(MyQueue.peek());
	System.out.println(MyQueue.poll());
	System.out.println(MyQueue.poll());
	System.out.println(MyQueue.poll());
	
	
}
}
