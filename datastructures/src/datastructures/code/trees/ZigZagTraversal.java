package datastructures.code.trees;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ZigZagTraversal {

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

	public void zigzagTraversal(Node root) {

		if (root == null)
			return;

		Queue<Node> queue = new LinkedList<>();
		Stack<Node> stack = new Stack<>();

		queue.add(root);
		boolean leftToRight = true;

		while (!queue.isEmpty()) {

			int levelSize = queue.size();

			for (int i = 0; i < levelSize; i++) {

				Node current = queue.poll();

				if (leftToRight) {
					System.out.print(current.data + " ");
				} else {
					stack.push(current);
				}

				if (current.left != null)
					queue.add(current.left);

				if (current.right != null)
					queue.add(current.right);
			}

			while (!stack.isEmpty()) {
				System.out.print(stack.pop().data + " ");
			}

			leftToRight = !leftToRight;
		}
	}

	public static void main(String[] args) {

		ZigZagTraversal tree = new ZigZagTraversal();

		tree.insert(50);
		tree.insert(30);
		tree.insert(70);
		tree.insert(20);
		tree.insert(40);
		tree.insert(60);
		tree.insert(80);

		tree.zigzagTraversal(tree.root);
	}

}