package datastructures.code.cyclicsort;

import java.util.HashSet;
import java.util.Set;

public class FindFirstKMissingPositiveNumbers {

	public static void main(String[] args) {

		int arr[] = { 3, -1, 4, 5, 5 }, k = 3;

		int i = 0;

		while (i < arr.length) {

			int currentNumber = arr[i];

			if (currentNumber >= 1 && currentNumber <= arr.length 
					&& arr[currentNumber - 1] != currentNumber) {

				int indexToSwap = currentNumber - 1;

				int temp = arr[i];
				arr[i] = arr[indexToSwap];
				arr[indexToSwap] = temp;

			} else {
				i++;
			}
		}

		for (int j = 0; j < arr.length; j++) {
			System.out.print(arr[j] + " ");
		}

		System.out.println();

		int count = 0;

		Set<Integer> set = new HashSet<>();

		for (int num : arr) {
			set.add(num);
		}

		for (int j = 0; j < arr.length && count < k; j++) {

			if (arr[j] != j + 1) {

				System.out.print((j + 1) + " ");
				count++;
			}
		}

		int candidate = arr.length + 1;

		while (count < k) {

			if (!set.contains(candidate)) {
				System.out.print(candidate + " ");
				count++;
			}

			candidate++;
		}
	}
}