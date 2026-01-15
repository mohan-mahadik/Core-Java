package com.stream;
//  Q.5 Given a list of integers, find the total number of elements present in the list using Stream functions?

import java.util.Arrays;
import java.util.List;

public class CountElements {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(5,10,15,20,25);
		
		long count = numbers.stream().count();
		System.out.println("Total Number of Elements ::"+ count);
		
	}

}
