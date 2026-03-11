package com.stack;

import java.util.NoSuchElementException;

public class StackbyArray {

	private int[] stack;
	private int top;

	public StackbyArray(int capacity) {
		stack = new int[capacity];
		top = -1;

	}

	public boolean isEmpty() {
		return top == -1;

	}

	public boolean isFull() {
		return top == stack.length - 1;
	}

	public void push(int x) {
		if (isFull()) {
			throw new IllegalStateException();
		} else {
			stack[++top] = x;

		}
	}

	public int pop() {
		if (isEmpty()) {
			throw new NoSuchElementException("Stack is Empty");

		}
		return stack[top--];

	}

	public static void main(String[] args) {
		 StackbyArray sta= new StackbyArray(5);
		 sta.push(5);
		 sta.push(3);
		 sta.push(4);
		 sta.push(6);
		 sta.push(5);
		 System.out.println(sta.pop());
		 System.out.println(sta.pop());
		 System.out.println(sta.pop());
		 System.out.println(sta.pop());
		 System.out.println(sta.pop());
		 System.out.println(sta.pop());

		 
		 
	}

}
