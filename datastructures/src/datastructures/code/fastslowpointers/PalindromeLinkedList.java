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

		while (current != null) {

			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}

		return prev;
	}

	public static void main(String[] args) {

		PalindromeLinkedList palindromeLinkedList = new PalindromeLinkedList();
		palindromeLinkedList.insert(1);
		palindromeLinkedList.insert(2);
		palindromeLinkedList.insert(0);
		palindromeLinkedList.insert(2);
		palindromeLinkedList.insert(1);
		
		System.out.println(palindromeLinkedList.isPalindrome());
	}

}
