package com.string;

public class ReverseStringBuilder {

	public static void main (String[] args) {
		String input = "Mohan";
		String Reverse = new StringBuilder(input).reverse().toString();
		System.out.println("Reverse String ::"+Reverse);
	}
}
