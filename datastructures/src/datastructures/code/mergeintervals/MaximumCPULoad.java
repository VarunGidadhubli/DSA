package datastructures.code.mergeintervals;

import java.util.Arrays;
import java.util.PriorityQueue;

public class MaximumCPULoad {

	public static void main(String[] args) {

		int[][] arr = { { 1, 7, 2 }, { 3, 6, 5 }, { 5, 8, 3 }, { 9, 12, 4 } };

		Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

		PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

		int currentLoad = 0;
		int maxLoad = 0;

		for (int[] job : arr) {

			// Remove jobs that have finished
			while (!minHeap.isEmpty() && minHeap.peek()[1] <= job[0]) {
				int[] finishedJob = minHeap.poll();
				currentLoad -= finishedJob[2];
			}

			// Add current job
			minHeap.offer(job);
			currentLoad += job[2];

			maxLoad = Math.max(maxLoad, currentLoad);
		}

		System.out.println(maxLoad);
	}
}