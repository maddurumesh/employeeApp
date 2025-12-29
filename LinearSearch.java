package employeeApp;

import java.util.Arrays;

public class LinearSearch {
	public static void main(String args[]) {
		int ar[] = { 12, 345, 2, 6, 7815, 222 };
		System.out.println(CountNumber(ar));
		System.out.println(findSecondLargest(ar));
		int ar1[] = { 1, 2, 3, 4, 5, 6, 6, 8 };
		System.out.println(missingNumber(ar1));
		int ar2[][] = { { 2, 65, 3, 1, 53, 33 }, { 5, 7, 8, 9 }, { 56, 5, 4 } };
		int target1 = 33;
		int ar5[] = searchArray(ar2, target1);
		System.out.println(Arrays.toString(ar5));
		System.out.println(searchArrayMax(ar2));
	}

	// count even number of digits in array
	public static int CountNumber(int ar[]) {
		int count = 0;
		if (ar.length == 0) {
			return -1;
		}
		for (int nums : ar) {
			if (even(nums)) {
				count++;
			}
		}

		return count;

	}

	// digits are even or not checking
	private static boolean even(int nums) {
		int numberOfDigits = digits(nums);

		return numberOfDigits % 2 == 0;
	}

	static int digits(int nums) {
		int count = 0;
		while (nums > 0) {
			count++;
			nums = nums / 10;
		}
		return count;
	}

	// in given array checking findSecondLargestnumber
	public static int findSecondLargest(int ar[]) {
		if (ar.length == 0) {
			return -1;
		}
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		for (int i = 0; i < ar.length; i++) {
			if (ar[i] > largest) {
				secondLargest = largest;
				largest = ar[i];
			} else if (ar[i] > secondLargest && ar[i] != largest) {
				secondLargest = ar[i];
			}
		}

		return secondLargest;

	}

	// traing to find missing number
	public static int missingNumber(int ar[]) {

		for (int i = 0; i < ar.length; i++) {
			int missingNumber1 = i + 1;
			if (ar[i] != missingNumber1) {
				return missingNumber1;
			}
		}
		return -1;

	}

	// print the duplicate number
	public static int duplicateElement(int ar[]) {

		for (int i = 0; i < ar.length; i++) {
			int missingNumber1 = i + 1;
			if (ar[i] != missingNumber1) {
				return missingNumber1;
			}
		}
		return -1;

	}

	// seach array index gievn target in 2d array
	public static int[] searchArray(int ar[][], int target) {
		for (int row = 0; row < ar.length; row++) {
			for (int col = 0; col < ar[row].length; col++) {
				if (ar[row][col] == target) {
					return new int[] { row, col };
				}
			}
		}
		return new int[] { -1, -1 };

	}

//search max element in 2d array
	public static int searchArrayMax(int ar[][]) {
		int max = ar[0][0];
		for (int row = 0; row < ar.length; row++) {
			for (int col = 0; col < ar[row].length; col++) {
				if (ar[row][col] > max) {
					max = ar[row][col];

				}
			}

		}
		return max;

	}

}