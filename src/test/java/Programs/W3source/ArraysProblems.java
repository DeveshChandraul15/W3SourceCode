package Programs.W3source;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

import org.testng.annotations.Test;

public class ArraysProblems {

	@Test
	public void sortArray() {
		int[] arr = { 2, 5, 1, 4, 6, 7 };
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
	}

	@Test
	public void addElement() {
		int[] arr = { 1, 34, 5, 6, 2, 4, 56, 25 };
		int new_value = 5;
		int index_position = 2;
		for (int i = arr.length - 1; i >= index_position; i++) {
			arr[i] = arr[i - 1];
			arr[index_position] = new_value;
			System.out.println(Arrays.toString(arr));
		}

	}

	@Test
	public void max_min() {
		int[] arr = { 1, 4, 5, 6, 2, 7 };
		int max = 0;
		int min = 1;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
			if (arr[i] < min) {
				min = arr[i];
			}

		}
		System.out.println("maximum is " + "\t" + max);
		System.out.println("minimum is" + "\t" + min);
	}

	@Test
	public void reverseArray() {
		int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
		for (int i = 0; i < arr.length / 2; i++) {
			int t = arr[i];
			arr[i] = arr[arr.length - 1 - i];
			arr[arr.length - 1 - i] = t;
		}

		System.out.println("" + Arrays.toString(arr));
	}

	@Test
	public void duplicates() {
		int[] arr = { 1, 2, 2, 3, 4, 5, 3, 6 };
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					System.out.println(arr[i]);
				}
			}
		}
	}

	@Test
	public void removeDuplicates() {
		int[] arr = { 1, 2, 2, 3, 4, 5, 3, 4, 6 };
		LinkedHashSet<Integer> s = new LinkedHashSet<Integer>();

	 for (int i = 0; i < arr.length; i++)
		s.add(arr[i]);

		System.out.print(s);

	}

	@Test
	public void secondLargest() {
		int[] arr = { 12, 35, 1, 10, 34, 1 };
		int secondLargest = 0;
		Arrays.sort(arr);
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] > secondLargest) {
				secondLargest = arr[i];
			}

		}
		System.out.println(secondLargest);
	}

	@Test
	public void secondSmallest() {
		int[] arr = { 1, 2, 4, 5, 6, 8, 23, 0 };
		int secondSmallest = Integer.MAX_VALUE;
		Arrays.sort(arr);
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < secondSmallest) {
				secondSmallest = arr[i];
			}
		}
		System.out.println(secondSmallest);
	}

	@Test
	public void listToarray() {
		ArrayList<Integer> lst = new ArrayList<Integer>();
		lst.add(2);
		lst.add(4);
		lst.add(5);
		lst.add(6);
		int[] arr = new int[lst.size()];
		lst.toArray();
		for (int a : arr) {
			System.out.println(arr);
		}
	}

	@Test
	public void missingNumber() {
		int total_num;
		int[] numbers = new int[] { 1, 2, 3, 4, 6, 7 };
		total_num = 7;
		int expected_num_sum = total_num * ((total_num + 1) / 2);
		int num_sum = 0;
		for (int i : numbers) {
			num_sum = num_sum + i;
		}
		System.out.print(expected_num_sum - num_sum);
	}

	@Test
	public void number_0() {
		int[] array_nums = { 50, 77, 12, 54, -11 };
		for (int number : array_nums) {
			if (number == 0 || number == -1) {
				System.out.println("contains");
			} else {
				System.out.println("not contains");
			}
		}
	}
	@Test		
	public void replaceEveryEle() {
		int arr[] = { 5, 1, 3, 2, 4 } ;
		int n=arr.length;
		for (int i = 0; i <= n - 2; i++)
	        arr[i] = arr[i + 1];

	    // Change the last element to -1
	    arr[n - 1] = -1;

	    // Print the updated array
	    for (int i = 0; i < n; i++)
	        System.out.print(arr[i] + " ");
	}

}
