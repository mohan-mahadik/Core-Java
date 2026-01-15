package com.stream;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// Q.9  Given a String, find the second repeated character in it using Stream functions?

public class SecondReapeatedChar {

	public static void main(String[] args) {

		String input = "streamexample";
		List<Character> reapeatedChars =  input.chars()
				.mapToObj(c ->(char)c)
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
				.entrySet()
				.stream()
				.filter(entry -> entry.getValue() > 1)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
		if(reapeatedChars.size() >= 2) {
			System.out.println("second reapeated character ::"+reapeatedChars.get(1));
		}else {
			System.out.println("second reapeated character not found ..");
		}
	}

}
