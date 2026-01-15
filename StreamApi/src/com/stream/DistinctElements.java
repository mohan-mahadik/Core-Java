package com.stream;

import java.util.Arrays;
import java.util.List;

// Q.28  Write a Java 8 program to print distinct elements from a list of integers.

public class DistinctElements {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(5, 3, 7, 3, 2, 5, 9, 2, 1);
		numbers.stream().distinct().forEach(n -> System.out.println("Distinct Number ::"+n));
	}

}
