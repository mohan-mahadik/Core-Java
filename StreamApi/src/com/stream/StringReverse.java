package com.stream;

import java.util.stream.Collectors;

public class StringReverse {

	public static void main (String[] args) {
		String input = "SpringBoot";
		String reverse = input.chars().mapToObj(c ->(char) c)
		.collect(Collectors.collectingAndThen(Collectors.toList(), 
				list ->{
		java.util.Collections.reverse(list);
		return list.stream()
				.map(String::valueOf)
				.collect(Collectors.joining());
				}
				));
		System.out.println("Reverse::"+reverse);
	
	}
}
