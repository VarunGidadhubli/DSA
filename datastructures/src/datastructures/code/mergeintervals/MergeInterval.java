package datastructures.code.mergeintervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeInterval {

	public static void main(String[] args) {

		int[][] arr = { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 15, 18 } };

		// Sort intervals by starting value
		Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

		List<int[]> list = new ArrayList<>();

		int[] current = arr[0];

		for (int i = 1; i < arr.length; i++) {

			if (arr[i][0] <= current[1]) {

				// Overlapping intervals: merge
				current[1] = Math.max(current[1], arr[i][1]);

			} else {

				// No overlap: add current interval
				list.add(current);
				current = arr[i];
			}
		}

		list.add(current);

		for (int[] interval : list) {
			System.out.println(Arrays.toString(interval));
		}
	}
}