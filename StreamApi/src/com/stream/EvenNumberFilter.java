package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Q.1 Given a list of integers, find out all the even numbers that exist in the list using Stream functions?

public class EvenNumberFilter {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(1,4,7,10,13,16,19,22);
		List<Integer> evenNumbers = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
		System.out.println("Even Numbers ::"+evenNumbers);
	}

}
