package com.stream;
// Q.14 Java 8 program to perform cube on list elements and filter numbers greater than 50.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CubeAndFilter {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(2, 3, 4, 5, 6, 7);
		List<Integer> result = numbers.stream()
				.map(n -> n * n * n) // cube each element
				.filter(n -> n > 50) // filter numbers greater than 50
				.collect(Collectors.toList());
		System.out.println("Cubed values greater than 50 ::"+result);
	}

}
