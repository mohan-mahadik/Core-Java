package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//Q.19 How to check if list is empty in Java 8 using Optional, if not null iterate through the list and print the object?

public class OPtionalListCheck {

	public static void main(String[] args) {

		List<String> list = Arrays.asList("Apple", "Banana", "Orange");
		Optional.ofNullable(list)
		.filter(l -> !l.isEmpty())// check if not empty
		.ifPresent(l -> l.forEach(System.out::println)); // print each element
	}

}
