package datastructures.code.fastslowpointers;

import java.util.ArrayList;
import java.util.List;

public class HappyNumber {

	public static void main(String[] args) {

		int number = 12;
		System.out.println(isHappyNumber(number));
	}

	private static boolean isHappyNumber(int number) {

		List<Integer> list = new ArrayList<Integer>();
		while (number != 1) {

			if (list.contains(number)) {
				return false;
			}

			list.add(number);
			number = square(number);
		}

		return true;

	}

	private static int square(int num) {

		int sum = 0;

		while (num > 0) {

			int digit = num % 10;
			sum += digit * digit;
			num = num / 10;
		}
		return sum;
	}
}