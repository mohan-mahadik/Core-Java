package com.stream;

import java.util.Arrays;
import java.util.List;

//Q.29 Write a Java 8 program to print names sorted in alphabetical order from a list.

public class SortNamesAlphabetically {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("John", "Alice", "Bob", "Diana", "Charlie");
		names.stream().sorted().forEach(name -> System.out.println(name));
	}

}
