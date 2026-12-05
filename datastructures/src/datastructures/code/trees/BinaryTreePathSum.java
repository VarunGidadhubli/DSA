package datastructures.code.trees;

public class BinaryTreePathSum {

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

	public boolean calculateSum(Node root, int sum, int target) {

		if (root == null) {
			return false;
		}

		sum = root.data + sum;

		if (root.left == null && root.right == null) {

			if (sum == target) {
				return true;
			}
		}

		return calculateSum(root.left, sum, target) || calculateSum(root.right, sum, target);

	}

	public static void main(String[] args) {

		BinaryTreePathSum tree = new BinaryTreePathSum();

		tree.insert(50);
		tree.insert(30);
		tree.insert(70);
		tree.insert(20);
		tree.insert(40);
		tree.insert(60);
		tree.insert(80);

		System.out.println(tree.calculateSum(tree.root, 0, 500));
	}

}