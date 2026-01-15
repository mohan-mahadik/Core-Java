package com.stream;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

//  Q.8 Given a String, find the first repeated character in it using Stream functions?

public class FirstRepeatedChar {

	public static void main(String[] args) {

		String input = "streamexample";
		Optional<Character> firstRepeated = input.chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
				.entrySet()
				.stream()
				.filter(entry -> entry.getValue()>1)
				.map(Map.Entry::getKey)
				.findFirst();
				if(firstRepeated.isPresent()) {
					System.out.println("First Repeated Character ::"+firstRepeated.get());
				}else {
					System.out.println("No Repeated Character Founds.");
				}
	}

}
