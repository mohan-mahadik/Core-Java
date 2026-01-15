package com.stream;

import java.util.Arrays;
import java.util.List;

// Q.26  Write a Java 8 program to map integers to their squares and print results.


public class SquareMapping {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(2,4,6,8,10);
		System.out.println("square of the numbers ::");
		numbers.stream().map(n -> n*n).forEach(System.out::println);
	}

}
