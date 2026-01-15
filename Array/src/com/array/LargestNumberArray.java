package com.array;

public class LargestNumberArray {

	public static void main(String[] args) {

		int [] numbers = {25,10,15,18,5,45};
		int max = numbers[0];
		
		for(int i = 1 ; i < numbers.length; i++) {
			if(numbers[i] > max) {
				max = numbers[i];
			}
		}
		System.out.println("Largets Number ::"+max);
		
		int min = numbers[0];
		for(int i = 1 ; i < numbers.length; i++) {
			if(numbers[i] < min) {
				min = numbers[i];
			}
		}
		System.out.println("Minimum Number ::"+min);
		
		int a [] = {4,3,5,2,1,6};
		
		int max1 = a[0];
		for(int i = 1 ; i < a.length; i++) {
			if(max1 < a[i]) {
				max1 = a[i];
			}
		}
		System.out.println("Max Number ::"+max1);
		
		
		int max2 = a[0];
		for(int i = 1 ; i < a.length; i++) {
			if(max2 > a[i]) {
				max2 = a[i];
			}
		}
		System.out.println("Min Number ::"+max2);
	}

}
