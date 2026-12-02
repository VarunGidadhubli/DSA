
package datastructures.code.linkedlist;

public class ReverseASublist {

	Node root;

	class Node {
		int value;
		Node next;

		Node(int value) {
			this.value = value;
		}
	}

	public void insertNode(int value) {
		Node node = new Node(value);

		if (root == null) {
			root = node;
		} else {
			Node current = root;

			while (current.next != null) {
				current = current.next;
			}

			current.next = node;
		}
	}

	public void subList(int left, int right) {

		if (root == null || left < 1 || left > right)
			return;

		int counter = 0;

		Node start = null;
		Node end = null;
		Node prev = null;
		Node next = null;

		Node currentNode = root;

		while (currentNode != null) {

			counter++;

			if (counter == left) {
				start = currentNode;
			} else if (counter < left) {
				prev = currentNode;
			}

			if (counter == right) {
				end = currentNode;
				next = currentNode.next;
				break;
			}

			currentNode = currentNode.next;
		}

		if (start == null || end == null)
			return;

		reverseSubList(prev, start, end, next);
	}

	public void reverseSubList(Node prev, Node start, Node end, Node next) {

		Node reversePrev = next;
		Node current = start;

		while (current != next) {

			Node temp = current.next;
			current.next = reversePrev;

			reversePrev = current;
			current = temp;
		}

		if (prev == null) {
			root = reversePrev;
		} else {
			prev.next = reversePrev;
		}
	}

	public void display() {
		Node current = root;

		while (current != null) {
			System.out.print(current.value + " -> ");
			current = current.next;
		}

		System.out.println("null");
	}

	public static void main(String[] args) {

		ReverseASublist list = new ReverseASublist();

		list.insertNode(1);
		list.insertNode(2);
		list.insertNode(3);
		list.insertNode(4);
		list.insertNode(5);
		list.insertNode(6);

		int left = 2;
		int right = 5;

		list.display();

		list.subList(left, right);

		list.display();
	}
}