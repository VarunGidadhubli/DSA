package datastructures.code.trees;

import java.util.ArrayList;

public class AllPathsForSum {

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

	public ArrayList<ArrayList<Node>> identifyMatchingSum(Node root, int sum, int target,
			ArrayList<ArrayList<Node>> allPaths, ArrayList<Node> currentPaths) {

		if (root == null) {
			return allPaths;
		}

		sum = root.data + sum;
		currentPaths.add(root);

		if (root.left == null && root.right == null) {

			if (sum == target) {
				allPaths.add(new ArrayList<>(currentPaths));
			}
		}

		identifyMatchingSum(root.left, sum, target, allPaths, currentPaths);
		identifyMatchingSum(root.right, sum, target, allPaths, currentPaths);
		currentPaths.remove(currentPaths.size() - 1);

		return allPaths;

	}

	public static void main(String[] args) {

		AllPathsForSum tree = new AllPathsForSum();
		ArrayList<ArrayList<Node>> allPaths = new ArrayList<>();
		ArrayList<Node> currentPaths = new ArrayList<>();

		tree.insert(50);
		tree.insert(30);
		tree.insert(70);
		tree.insert(20);
		tree.insert(40);
		tree.insert(60);
		tree.insert(80);

		ArrayList<ArrayList<Node>> finalPaths = tree.identifyMatchingSum(tree.root, 0, 100, allPaths, currentPaths);

		for (ArrayList<Node> currentPath : finalPaths) {

			for (Node node : currentPath) {
				System.out.print(node.data + " ");
			}
			System.out.println();
		}
	}

}