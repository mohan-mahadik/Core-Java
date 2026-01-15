package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;

// Q.6 Given a list of integers, find the maximum value element present in it using Stream functions?

public class MaxValue {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10,25,5,40,32);
		OptionalInt max = numbers.stream().mapToInt(Integer::intValue).max();
		
		if(max.isPresent()) {
			System.out.println("Maximum Value ::"+max.getAsInt());
		}else {
			System.out.println("List Is Empty.");
		}
		
		Integer max1 = numbers.stream()
                .max(Integer::compare)
                .orElseThrow(() -> new RuntimeException("List is empty"));
        
		System.out.println("Maximum value: " + max1);

	}

}
