package com.stack;

public class StackbyLinkedList {
	private static class Node {
		int data;
		Node next;

		Node(int data) {
			this.data = data;
			this.next = null;
		}

	}

	private Node top;

	StackbyLinkedList() {
		top = null;

	}

	public void push(int data) {
		Node newNode = new Node(data);
		newNode.next = top;
		top = newNode;
		System.out.println("Data has been pushed");
	}

	public int pop() {
		if (top == null) {
			System.out.println("stack is Empty");
			return -1;
		} else {
			int temp = top.data;
			top = top.next;
			return temp;
		}
	}

	public static void mian(String[] args) {
		StackbyLinkedList sta = new StackbyLinkedList();
		sta.push(9);
		sta.push(5);
		sta.push(6);
		sta.push(7);
		sta.push(8);
		System.out.println(sta.pop());
		System.out.println(sta.pop());
	}
}
