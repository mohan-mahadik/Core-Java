package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListToMapExample {

	public static void main (String[] args) {
		
		List<Integer> list = Arrays.asList(1,2,3,4,5);
		
		Map<Integer,Integer> map = 
				list.stream()
				.collect(Collectors.toMap(num -> num, num -> num * num));
		System.out.println(map);
	}
}
