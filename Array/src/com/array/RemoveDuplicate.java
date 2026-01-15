package com.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicate {

	public static void main(String[] args) {

		Integer [] numbers = {1,2,3,2,5,1,6,3,7};
		// using HashSet
		Set<Integer> uniqueset = new HashSet<>(Arrays.asList(numbers));
		Integer [] uniqueNumber = uniqueset.toArray(new Integer[0]);
		System.out.println("Original ::"+Arrays.toString(numbers));
		System.out.println("Without Duplicate ::"+Arrays.toString(uniqueNumber));
		
	}

}
