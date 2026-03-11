package com.dslinkedist;

public class LinkedListofEmployee {

	Node head;

	class Node {
		Employee data;
		Node next;

		Node(Employee data) {
			this.data = data;
			this.next = null;
		}
	}

	public void insert(Employee emp) {

		Node newNode = new Node(emp);

		if (head == null) {
			head = newNode;
			return;
		}

		Node temp = head;

		while (temp.next != null) {
			temp = temp.next;
		}

		temp.next = newNode;
	}

	public void display() {

		Node temp = head;

		while (temp != null) {
			System.out.println(temp.data);
			temp = temp.next;
		}
	}

	public void search(int id) {

		Node temp = head;
		boolean found = false;

		while (temp != null) {
			if (temp.data.id == id) {
				System.out.println("Employee Found: " + temp.data);
				found = true;
				break;
			}
			temp = temp.next;
		}

		if (!found) {
			System.out.println("Employee not found");
		}
	}

	public static void main(String[] args) {

		LinkedListofEmployee list = new LinkedListofEmployee();

		list.insert(new Employee(101, "John", 50000));
		list.insert(new Employee(102, "Cathy", 60000));
		list.insert(new Employee(103, "Wick", 55000));

		System.out.println("Employee List:");
		list.display();

		System.out.println("\nSearch Employee:");
		list.search(102);
	}
}
