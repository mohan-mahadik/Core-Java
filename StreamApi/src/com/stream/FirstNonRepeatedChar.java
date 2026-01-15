package com.stream;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// Q.6 Given a String, find the first non-repeated character in it using Stream functions?

public class FirstNonRepeatedChar {

	public static void main(String[] args) {

		String input = "swiss";
		Character result = input.chars() // returns an Intstream 
				.mapToObj(c -> (char)c) // convert int to character
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap :: new,Collectors.counting()
						))
				.entrySet()
				.stream()
				.filter(entry->entry.getValue()==1)
				.map(Map.Entry:: getKey)
				.findFirst()
				.orElse(null); // or throw exception is prepared
		
		if(result != null) {
			System.out.println("First NonRepeated Character ::"+result);
		}else {
			System.out.println("No non reapeated character .");
		}
	}

}
