package com.stream;

import java.util.Arrays;
import java.util.List;

//  Write a Java 8 program to check if any number in a list is even using anyMatch() method
public class EvenNumberCheck {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(11, 23, 35, 42, 57);
		boolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0);
		
		if(hasEven) {
			System.out.println("The list contains at least even number.");
		}else {
			System.out.println("The list does not contain any even number.");
		}
	}

}
