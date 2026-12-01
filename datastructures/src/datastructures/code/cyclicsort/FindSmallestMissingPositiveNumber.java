package datastructures.code.cyclicsort;

public class FindSmallestMissingPositiveNumber {

	public static void main(String[] args) {

		int arr[] = { 3, -2, 0, 1, 2 };

		for (int i = 0; i < arr.length; i++) {

			while (i < arr.length) {

				int currentNumber = arr[i];

				if (currentNumber >= 1 && currentNumber <= arr.length && arr[currentNumber - 1] != currentNumber) {

					int indexToSwap = currentNumber - 1;

					int temp = arr[i];
					arr[i] = arr[indexToSwap];
					arr[indexToSwap] = temp;

				} else {
					i++;
				}
			}
		}

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != i + 1) {
				System.out.println("Smallest missing positive number is " + (i + 1));
				return;
			}
		}

		System.out.println("Smallest missing positive number is " + (arr.length + 1));
	}

}