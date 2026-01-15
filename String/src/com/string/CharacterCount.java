package com.string;

import java.util.HashMap;
import java.util.Map;

// Write a program to print the count of each character in a String?

public class CharacterCount {

	public static void main(String[] args) {

		String input = "programming";
		// convert string to char array
		char[] chars = input.toCharArray();
		// create a map to store character count
		Map<Character,Integer> charCountMap = new HashMap<>();
		// loop through each character
		for(char c : chars) {
			// update the count in the map
			charCountMap.put(c, charCountMap.getOrDefault(c,0)+1);
		}
		for(Map.Entry<Character, Integer> entry :charCountMap.entrySet()) {
			System.out.println(entry.getKey()+":"+entry.getValue());
		}
	}

}
