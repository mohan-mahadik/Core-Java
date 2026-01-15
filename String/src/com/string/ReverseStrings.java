package com.string;

public class ReverseStrings {

	public static void main (String[]args) {
		String input = "Microservices";
		String reversed = new StringBuilder(input).reverse().toString();
		System.out.println("Reversed String :"+reversed);
	}
}
