package com.stream;

import java.util.stream.IntStream;

public class FactorialNum {

	public static void main (String[]args) {
		int num = 5 ;
		
		long factorial = IntStream.rangeClosed(1, num)
				.reduce(1, (a,b)-> a*b) ;
		System.out.println("Factorial of"+num+"="+factorial);
	}
}
