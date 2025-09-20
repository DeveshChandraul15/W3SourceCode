package Programs.W3source;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;

import org.testng.annotations.Test;

public class MisceleniousProblems {

	@Test
	public void addElement() {
		int[] arr = { 2, 4, 6, 8, 10 };

		int size = arr.length;

		int newPosition = 2;
		int newElement = 7;

		for (int i = size - 1; i > newPosition; i--) {
			arr[i] = arr[i - 1];
		}
		arr[newPosition] = newElement;
		size++;

		for (int i = 0; i < size; i++) {
			System.out.print(arr[i] + " ");
		}

	}

	/*
	 * @Test public void removeElement() { int[] arr= {1,2,4,5,6,7}; int removeIndex
	 * = 1; for (int i = removeIndex; i < arr.length - 1; i++) { arr[i] = arr[i +
	 * 1]; } System.out.println(Arrays.toString(arr)); }
	 * 
	 * @Test public void removeDuplicates() { int[] arr= {1,2,3,4,1,5,6,5};
	 * LinkedHashSet<Integer> s=new LinkedHashSet<Integer>(); for(int
	 * i=0;i<arr.length;i++) { s.add(arr[i]); System.out.print(s); }
	 */
	/*
	 * @Test public void secondLargest() { int[] arr= {1,2,3,4,5,6,7,9}; int
	 * secondLargest=0; Arrays.sort(arr); for(int i=0;i<arr.length-1;i++) {
	 * if(arr[i]>secondLargest) { secondLargest=arr[i]; }
	 * 
	 * } System.out.println("second Largest is "+ " "+ secondLargest); }
	 */
	@Test
	public void secondSmallest() {
		int[] arr = { 1, 2, 3, 4, 5, 6, 4, 9 };
		int secondSmallest = Integer.MAX_VALUE;
		Arrays.sort(arr);
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < secondSmallest) {
				secondSmallest = arr[i];
			}
		}
		System.out.println("Second Smallest" + " " + secondSmallest);
	}
}
