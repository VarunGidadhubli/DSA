package datastructures.code.fastslowpointers;

public class PalindromeLinkedList {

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

	public boolean isPalindrome() {

		Node slow = head;
		Node fast = head;

		while (fast != null && fast.next != null) {

			slow = slow.next;
			fast = fast.next.next;
		}

		Node reversedList = reverseList(slow);

		Node firstHalf = head;
		Node secondHalf = reversedList;

		while (secondHalf != null) {

			if (firstHalf.data != secondHalf.data) {
				return false;
			}

			firstHalf = firstHalf.next;
			secondHalf = secondHalf.next;
		}

		return true;

	}

	public Node reverseList(Node head) {

		Node prev = null;
		Node next = null;
		Node current = head;

		while (current.next != null) {

			next = current.next;// 40
			current.next = prev;// null
			prev = current;// 10
			current = next;// 40
		}

		return prev;
	}

	public static void main(String[] args) {

		PalindromeLinkedList palindromeLinkedList = new PalindromeLinkedList();
		palindromeLinkedList.insert(10);
		palindromeLinkedList.insert(40);
		palindromeLinkedList.insert(60);
		palindromeLinkedList.insert(70);
		palindromeLinkedList.insert(80);
	}

}
