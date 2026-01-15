package com.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestWordLength {

	public static void main (String[]args) {
		String sentence = "java stream API is very powerful";
		
		int longestLength =
				Arrays.stream(sentence.split("\\s+"))
				.mapToInt(String::length)
				.max()
				.orElse(0);
		System.out.println("Longest word length ="+longestLength);
		
	/*
		List<String> words = List.of("insurance", "policy", "premium", "claimprocessing");
		int maxLen =
				words.stream()
				.mapToInt(String::length)
				.max()
				.orElse(0);
		System.out.println(maxLen);
		

		String sentence;
		String longestWord =
		        Arrays.stream(sentence.split("\\s+"))
		              .max(Comparator.comparingInt(String::length))
		              .orElse("");

		System.out.println(longestWord);
*/
	}
}
