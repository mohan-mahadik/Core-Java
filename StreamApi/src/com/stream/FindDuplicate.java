package com.stream;
// Q.3 How to find duplicate elements in a given integers list in java using Stream functions?

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicate {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 2, 3, 5, 6, 1);
		
		Set<Integer> seen = new HashSet<>();
		List<Integer> duplicate = numbers.stream()
				.filter(n -> !seen.add(n)) // add() returns false if element already exists
				.distinct()   //  // to get each duplicate only once
				.collect(Collectors.toList());
		System.out.println("Duplicate Elements ::"+duplicate);
		
	}

}
