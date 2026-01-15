package com.stream;

import java.util.Arrays;
import java.util.List;

//  Q.25  Write a Java 8 program to filter and print even numbers from a list.

public class EvenNumber {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 15, 22, 33, 40, 55, 60);
		System.out.println("Even numbers in the list ::");
		numbers.stream().filter(n -> n%2 == 0).forEach(System.out::println);
	}

}
