package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Q.18  How to find only duplicate elements with its count from the String ArrayList in Java8?

public class DuplicateFinder {

	public static void main(String[] args) {

		List <String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple", "kiwi");
		// find duplicate with there count 
		Map<String,Long> duplicates = words.stream()
				.collect(Collectors.groupingBy(s -> s,Collectors.counting())) // group and count
				.entrySet()
				.stream()
		        .filter(entry -> entry.getValue() > 1) // only keep duplicate
		        .collect(Collectors.toMap(Map.Entry::getKey,
		        		Map.Entry ::getValue));
		
	//	duplicates.forEach(word,count)  ->
	//	System.out.println(word +"=>"+count);
		
		 // Print result
        duplicates.forEach((word, count) ->
            System.out.println(word + " => " + count));
	}

}
