package com.array;

import java.util.Arrays;

public class SecondLargest {

	public static int findSecondLargest(int [] arr) {
		Arrays.sort(arr);
		return arr[arr.length-2];
	}
	public static void main(String[] args) {

		int [] numbers = {10,5,20,8,15};
		System.out.println("Second Largest Number ::"+findSecondLargest(numbers));
	}

}
