package com.dslinkedist;

public class DoubleLinkedlist {

	Node head;

	class Node {
		int data;
		Node next;
		Node prev;

		Node(int data) {
			this.data = data;
			this.next = null;
			this.prev = null;
		}
	}
	public void insertAtFirst(int newData) {

		Node newNode = new Node(newData);

		if (head == null) {
			head = newNode;
			return;
		}

		newNode.next = head;
		head.prev = newNode;

		head = newNode;
	}

	public void insertAtEnd(int newData) {

		Node newNode = new Node(newData);

		if (head == null) {
			head = newNode;
			return;
		}

		Node temp = head;

		while (temp.next != null) {
			temp = temp.next;
		}

		temp.next = newNode;
		newNode.prev = temp;
	}

	
	public void displayForward() {
		Node temp = head;

		while (temp != null) {
			System.out.print(temp.data);
			temp = temp.next;
		}
		System.out.println();
	}

	public void displayBackward() {

		Node temp = head;

		if (temp == null)
			return;

		while (temp.next != null) {
			temp = temp.next;
		}

		while (temp != null) {
			System.out.print(temp.data);
			temp = temp.prev;
		}
		System.out.println();
	}

	public static void main(String[] args) {

		DoubleLinkedlist list = new DoubleLinkedlist();

		list.insertAtFirst(30);
		list.insertAtFirst(20);
		list.insertAtFirst(10);

		list.insertAtEnd(40);
		list.insertAtEnd(50);

		System.out.println("Forward:");
		list.displayForward();

		System.out.println("Backward:");
		list.displayBackward();
	}
}