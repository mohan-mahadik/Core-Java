package com.stream;
// Q.16 How to use map to convert object into Uppercase in Java 8?

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UpperCaseString {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("john", "alice", "bob");
		List<String> upperNames = names.stream()
				.map(String::toUpperCase)
				.collect(Collectors.toList());
		System.out.println("uppercase names ::"+upperNames);
	}

}
