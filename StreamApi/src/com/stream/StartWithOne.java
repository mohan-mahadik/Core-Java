package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Q.2  Given a list of integers, find out all the numbers starting with 1 using Stream functions?


public class StartWithOne {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 15, 23, 45, 19, 123, 91, 1, 105);
		List<Integer> startswithone = numbers.stream().filter(n -> Integer.toString(n).startsWith("1")).collect(Collectors.toList());
		System.out.println("Numbers Starting with one ::"+startswithone);
		
		
	}

}
