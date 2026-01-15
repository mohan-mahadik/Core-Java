package com.array;

public class ManualArraySort {

	public static void main(String[] args) {

		int [] array = {5,3,8,1,2};
		System.out.println("Original Array ::");
		
		for(int num : array) {
			System.out.println(num+" ");
		}
		
		// Bubble Sort logic
		
		for(int i = 0 ; i < array.length-1 ; i++) {
			for(int j = 0 ; j < array.length-1-i;j++) {
				if(array[j] > array[j+1]) {
					// swap array[j] and array [j+1]
					int temp = array[j];
					array[j] = array[j+1];
					array[j+1] = temp ;
				}
			}
		}
		System.out.println("\n Sorted Array :");
		for(int num : array) {
			System.out.println(num+ " ");
		}
	}

}
