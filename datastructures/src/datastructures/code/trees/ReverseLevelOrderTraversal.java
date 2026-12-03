package datastructures.code.trees;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseLevelOrderTraversal {

	Node root;

	class Node {

		int data;
		Node left;
		Node right;

		Node(int value) {
			data = value;
		}
	}

	public void insert(int value) {

		root = insertNode(root, value);
	}

	private Node insertNode(Node current, int value) {

		if (current == null) {
			return new Node(value);
		}

		if (value < current.data) {
			current.left = insertNode(current.left, value);
		} else {
			current.right = insertNode(current.right, value);
		}

		return current;
	}

	public Stack<Node> reverseLevelOrderTraversal(Node root) {

		if (root == null)
			return new Stack<Node>();

		Queue<Node> queue = new LinkedList<>();
		Stack<Node> stack = new Stack<Node>();
		queue.add(root);

		while (!queue.isEmpty()) {

			Node current = queue.poll();
			stack.add(current);

			if (current.left != null) {
				queue.add(current.left);
			}

			if (current.right != null) {
				queue.add(current.right);
			}
		}
		
		return stack;
	}

	public static void main(String[] args) {

		ReverseLevelOrderTraversal tree = new ReverseLevelOrderTraversal();

		tree.insert(50);
		tree.insert(30);
		tree.insert(70);
		tree.insert(20);
		tree.insert(40);
		tree.insert(60);
		tree.insert(80);
		
		Stack<Node> stack = tree.reverseLevelOrderTraversal(tree.root);
		
		while(!stack.isEmpty()) {
			System.out.print(stack.pop().data+" ");
		}
	}

}