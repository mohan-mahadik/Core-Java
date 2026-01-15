package com.stream;

import java.util.stream.IntStream;

public class PrimeStream {

	public static void main (String[] args) {
		int num = 29 ;
		
		boolean isPrime = num > 1 &&
				IntStream.rangeClosed(2, (int) Math.sqrt(num))
				.noneMatch(i -> num % i == 0);
		System.out.println(isPrime ? "Prime" : "Not Prime"
				+ "");
	}
}
