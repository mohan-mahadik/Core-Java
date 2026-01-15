package com.stream;

import java.util.Arrays;
import java.util.List;

// Q.27  Write a Java 8 program to print the lengths of strings in a list.

public class StringLengthPrinter {

	public static void main(String[] args) {

		// create list of strings 
		List<String> strings = Arrays.asList("apple", "banana", "cherry", "date");
		strings.stream().forEach(s -> System.out.println("String :"+s+",Length :"+s.length()));
	}

}
