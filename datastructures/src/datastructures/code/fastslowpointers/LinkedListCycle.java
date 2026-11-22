package datastructures.code.fastslowpointers;

public class LinkedListCycle {

	Node head;

	class Node {

		int data;
		Node next;

		Node(int value) {
			data = value;
		}
	}

	public void insert(int value) {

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

	public void createCycle(int value) {
		Node current = head;
		Node target = null;

		while (current.next != null) {

			if (current.data == value) {
				target = current;
			}

			current = current.next;
		}

		if (current.data == value) {
			target = current;
		}

		if (target != null) {
			current.next = target;
		}
	}

	public boolean detectCycle() {

		Node slowPointer = head;
		Node fastPointer = head;

		while (fastPointer != null && fastPointer.next != null) {

			fastPointer = fastPointer.next.next;
			slowPointer = slowPointer.next;

			if (fastPointer == slowPointer) {
				return true;
			}
		}

		return false;
	}
	
	public Node detectMiddleNode() {
		
		Node slow = head;
		Node fast = head;
		
		while(fast!=null && fast.next!=null) {
			
			slow=slow.next;
			fast=fast.next.next;
		}
		
		return slow;
	}

	public static void main(String args[]) {

		LinkedListCycle linkedListCycle = new LinkedListCycle();
		linkedListCycle.insert(10);
		linkedListCycle.insert(40);
		linkedListCycle.insert(60);
		linkedListCycle.insert(70);
		linkedListCycle.insert(80);

		linkedListCycle.createCycle(40);
		System.out.println(linkedListCycle.detectCycle());
	}
}