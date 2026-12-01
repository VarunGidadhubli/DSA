package datastructures.code.cyclicsort;

public class FindCorruptPair {

	public static void main(String[] args) {

		int arr[] = { 3, 1, 2, 3, 6, 4 };

		for (int i = 0; i < arr.length;) {

			while (arr[i] != i + 1) {

				int currentNumber = arr[i];
				int indexToSwap = currentNumber - 1;
				int numToSwap = arr[indexToSwap];

				if (currentNumber == numToSwap) {
					break;
				}

				arr[indexToSwap] = currentNumber;
				arr[i] = numToSwap;
			}
			i++;
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != i + 1) {
				System.out.println("Missing element is " + (i + 1));
				System.out.println("Duplicate element is " + arr[i]);
				break;
			}
		}
	}
}