package com.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// Q.11 Given a list of integers, sort all the values present in it in descending order using Stream functions?

public class DescendingSortExample {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 3, 15, 7, 8, 23, 1);
		List<Integer> sortedDescending = numbers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("sorted in descending order ::"+sortedDescending);
	}

}
