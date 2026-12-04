package datastructures.code.trees;

import java.util.LinkedList;
import java.util.Queue;

public class LevelMaximumInBinaryTree {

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

	public void levelMaximumInBinaryTree(Node root) {

		if (root == null)
			return;

		Queue<Node> queue = new LinkedList<>();
		queue.add(root);

		while (!queue.isEmpty()) {

			int levelSize = queue.size();
			int max = Integer.MIN_VALUE;

			for (int i = 0; i < levelSize; i++) {

				max = Math.max(max, queue.peek().data);

				Node currentNode = queue.peek();

				if (currentNode.left != null) {
					queue.add(currentNode.left);
				}

				if (currentNode.right != null) {
					queue.add(currentNode.right);
				}

				queue.poll();
			}
			System.out.print(max + " ");
		}
	}

	public static void main(String[] args) {

		LevelMaximumInBinaryTree tree = new LevelMaximumInBinaryTree();

		tree.insert(50);
		tree.insert(30);
		tree.insert(70);
		tree.insert(20);
		tree.insert(40);
		tree.insert(60);
		tree.insert(80);

		tree.levelMaximumInBinaryTree(tree.root);
	}

}
