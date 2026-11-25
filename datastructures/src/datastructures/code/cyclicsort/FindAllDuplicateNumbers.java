package datastructures.code.cyclicsort;

public class FindAllDuplicateNumbers {

	public static void main(String[] args) {

		int arr[] = { 5, 4, 7, 2, 3, 5, 3 };

		for (int i = 0; i < arr.length; i++) {

			while (i < arr.length) {

				int currentNumber = arr[i];// 5
				int indexToReplace = currentNumber - 1;

				if (currentNumber != arr[indexToReplace]) {

					int temp = arr[indexToReplace];
					arr[indexToReplace] = currentNumber;
					arr[i] = temp;
				} else {
					i++;
				}
			}
		}

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != i + 1) {
				System.out.print(arr[i] + " ");
			}
		}
	}
}