package com.array;
// Write a Program to find the Maximum element in an array?

public class MaxElementInArray {

	public static void main(String[] args) {


		int [] numbers = {12, 45, 67, 23, 89, 34, 99, 5};
		int max = numbers[0];
		
		for(int i = 1 ; i < numbers.length; i++) {
			if(numbers[i] > max) {
				max = numbers[i];
			}
		}
		System.out.println("Maximum Element in the Array ::"+max);
	}

}
