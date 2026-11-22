package datastructures.code.cyclicsort;

public class FindDuplicateNumber {

	public static void main(String[] args) {

		int arr[] = { 1, 4, 4, 3, 2 };

		for (int i = 0; i < arr.length;) {

			while (arr[i] != i + 1) {

				int currentNumber = arr[i];
				int currentIndex = i;
				int indexToReplace = currentNumber - 1;
				int temp = arr[indexToReplace];

				if (temp == currentNumber) {
					System.out.println("Duplicate is " + temp);
					return;
				}

				arr[indexToReplace] = currentNumber;
				arr[currentIndex] = temp;
			}
			i++;
		}
	}
}