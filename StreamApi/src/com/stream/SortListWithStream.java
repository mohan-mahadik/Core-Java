package com.stream;
// Q.10  Given a list of integers, sort all the values present in it using Stream functions?


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortListWithStream {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(7,5,3,2,4,8,9,1);
		// sort in ascending order using stream 
		
		List<Integer> sortedList = numbers.stream().sorted().collect(Collectors.toList());
		System.out.println("Sorted List ::"+sortedList);
		
	}

}
