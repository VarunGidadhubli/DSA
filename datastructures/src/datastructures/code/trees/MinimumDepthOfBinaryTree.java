package datastructures.code.trees;

import java.util.LinkedList;
import java.util.Queue;

public class MinimumDepthOfBinaryTree {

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

	public int minimumDepthOfBTree(Node root) {

		if (root == null)
			return 0;

		Queue<Node> queue = new LinkedList<>();
		queue.add(root);
		int depth = 1;

		while (!queue.isEmpty()) {

			int levelSize = queue.size();
			for (int i = 0; i < levelSize; i++) {

				Node currentNode = queue.peek();

				if (currentNode.left != null) {
					queue.add(currentNode.left);
				}

				if (currentNode.right != null) {
					queue.add(currentNode.right);
				}
				queue.poll();

				if (currentNode.left == null && currentNode.right == null) {
					return depth;
				}
			}

			depth++;
		}

		return depth;
	}

	public static void main(String[] args) {

		MinimumDepthOfBinaryTree tree = new MinimumDepthOfBinaryTree();

		tree.insert(50);
		tree.insert(30);
		tree.insert(70);
		tree.insert(20);
		tree.insert(40);
		tree.insert(60);
		tree.insert(80);

		System.out.println("Minimum depth of tree " + tree.minimumDepthOfBTree(tree.root));
	}

}