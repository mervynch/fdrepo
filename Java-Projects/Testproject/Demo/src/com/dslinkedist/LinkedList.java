package com.dslinkedist;

public class LinkedList {
	Node head;

	class Node {
		int data;
		Node next;

		Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	public void insertAtfirst(int newData) {
		Node newNode = new Node(newData);
		newNode.next = head;
		head = newNode;
	}

	public void insertAfterNode(int prevData, int newData) {
		Node temp = head;
		while (temp != null) {
			if (temp.data == prevData) {
				Node newNode = new Node(newData);
				newNode.next = temp.next;
				temp.next = newNode;
				return;

			}
			temp = temp.next;
		}
	}

	public void insertAtEnd(int newData) {
		Node newNode = new Node(newData);
		if (head == null) {
			head = newNode;
			return;
		} else {
			Node last;
			last = head;
			while (last.next != null) {
				last = last.next;
			}
			// move the controler to the last after comlpetion of a loop
			last.next = newNode;
		}
	}

public void deleteNode(int value) {
	boolean found =searchNode(value);
	if (head.data==value) {
		head=head.next;
	}
	else {
Node temp=head.next;
Node prev=head;
	
while(temp!=null) {
	if(temp.data==value) {
		prev.next=temp.next;
		
	}
	prev=prev.next;
	temp=temp.next;
}
	
	}
		System.out.println("element not found");
	

}

	public boolean searchNode(int key) {
		Node temp = head;
		while (temp != null) {
			if (temp.data == key) {

				return true;
			} else {
				temp = temp.next;
				return false;

			}
		}
		return false;

	}

	public void printList() {
		Node temp = head;
		while (temp != null) {
			System.out.println(temp.data);
			temp = temp.next;
		}
	}

	public static void main(String[] args) {
		LinkedList nodeList = new LinkedList();
		nodeList.insertAtEnd(5);
		nodeList.insertAtEnd(4);
		nodeList.insertAtEnd(3);
		nodeList.insertAtEnd(6);
		nodeList.insertAtEnd(2);

		nodeList.printList();
		nodeList.insertAfterNode(2, 10);
		nodeList.printList();
		boolean result = nodeList.searchNode(5);
		System.out.println(result);
		nodeList.deleteNode(6);
		nodeList.printList();

	}

}
