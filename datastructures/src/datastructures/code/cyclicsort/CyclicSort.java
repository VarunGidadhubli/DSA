package datastructures.code.cyclicsort;

public class CyclicSort {

	public static void main(String[] args) {

		int[] arr = { 3, 1, 5, 4, 2 };

		for (int i = 0; i < arr.length;) {

			while (arr[i] != i + 1) {

				int currentNumber = arr[i];
				int currentIndex = i;
				int indexToReplace = currentNumber - 1;
				int temp = arr[indexToReplace];
				arr[indexToReplace] = currentNumber;
				arr[currentIndex] = temp;
			}
			i++;
		}
		
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}

	}
}