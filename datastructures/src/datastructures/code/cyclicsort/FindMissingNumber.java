package datastructures.code.cyclicsort;

public class FindMissingNumber {

	public static void main(String[] args) {

		int arr[] = { 4, 0, 3, 1 };

		for (int i = 0; i < arr.length;) {

			while (arr[i] != i && arr[i] < arr.length) {

				int currentNumber = arr[i];
				int currentIndex = i;
				int indexToReplace = currentNumber;
				int temp = arr[indexToReplace];
				arr[indexToReplace] = currentNumber;
				arr[currentIndex] = temp;
			}
			i++;
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != i) {
				System.out.println("Missing number: " + i);
				break;
			}
		}
	}
}