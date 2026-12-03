package datastructures.code.linkedlist;

public class RotateLinkedList {

	Node head;

	class Node {
		int data;
		Node next;
		Node prev;

		Node(int value) {
			data = value;
		}
	}

	public void insert(Integer value) {

		Node node = new Node(value);

		if (head == null) {
			head = node;
		} else {

			Node current = head;

			while (current.next != null) {
				current = current.next;
			}
			current.next = node;
		}
	}

	public void rotateLinkedList(int numberOfRotations) {

		if (head == null || head.next == null || numberOfRotations == 0)
			return;

		int length = 1;
		Node tail = head;

		while (tail.next != null) {
			tail = tail.next;
			length++;
		}

		int rotations = numberOfRotations % length;

		if (rotations == 0)
			return;

		int newTailPosition = length - rotations;
		Node newTail = head;

		for (int i = 1; i < newTailPosition; i++) {
			newTail = newTail.next;
		}

		tail.next = head;
		head = newTail.next;
		newTail.next = null;
	}

	public void printList() {

		Node current = head;

		while (current != null) {
			System.out.print(current.data + " ");
			current = current.next;
		}

		System.out.println();
	}

	public static void main(String[] args) {

		RotateLinkedList list = new RotateLinkedList();

		list.insert(10);
		list.insert(20);
		list.insert(30);
		list.insert(40);
		list.insert(50);

		System.out.println("Before rotation");
		list.printList();

		System.out.println("After rotation");
		list.rotateLinkedList(2);
		list.printList();
	}

}