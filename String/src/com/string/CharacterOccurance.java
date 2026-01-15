package com.string;

import java.util.HashMap;
import java.util.Map;

public class CharacterOccurance {
	public static void main(String[] args) {

		String str = "Mohan Mahadik";
		charOccuranceCount(str);
	}
		public static void charOccuranceCount(String str) {
			Map<Character,Integer> charCount = new HashMap<>();
			for(char ch : str.toCharArray()) {
				if(ch != ' ') {
					charCount.put(ch, charCount.getOrDefault(ch,0)+1);
				}
			}
		
		for(Map.Entry<Character, Integer> entry : charCount.entrySet()) {
			System.out.println(entry.getKey()+":"+entry.getValue());
		}
	}
}
