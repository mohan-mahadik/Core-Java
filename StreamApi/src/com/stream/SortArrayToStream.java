package com.stream;

import java.util.Arrays;
import java.util.stream.IntStream;

// Q.15 Write a Java 8 program to sort an array and then convert the sorted array into Stream ?

public class SortArrayToStream {

	public static void main(String[] args) {

		int [] array = {5,3,9,1,7};
		// sort the array
		Arrays.sort(array);
		// converts the sorted array into stream 
		IntStream  stream = Arrays.stream(array);
		// Print elements from the stream 
		System.out.println("Sorted Arrays as stream ::");
		stream.forEach(System.out::println);
	}

}
