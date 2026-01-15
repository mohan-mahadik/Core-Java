package com.stream;

import java.util.stream.IntStream;

public class FactorialStream {

	public static void main (String [] args) {
		int num = 7 ;
		
		int factorial = IntStream.rangeClosed(1, num).reduce(1, (a,b) -> a * b);
		System.out.println("Factorial of "+num+"="+factorial);
	}
}
