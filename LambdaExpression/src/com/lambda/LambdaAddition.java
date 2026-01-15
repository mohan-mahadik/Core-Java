package com.lambda;
// Write a Java 8 program using a lambda expression to add two integers.

public class LambdaAddition {

	public static void main(String[] args) {

		// lambda expression to add two integer 
		AddOperation addition = (a,b) -> a+b ;
		
		int result = addition.add(10, 20);
		System.out.println("Sum ::"+result);
	}

}
