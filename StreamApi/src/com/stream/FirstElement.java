package com.stream;
// Q.4 Given the list of integers, find the first element of the list using Stream functions
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FirstElement {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10,20,30,40,50);
		
		Optional <Integer> firstElement = numbers.stream().findFirst();
		firstElement.ifPresentOrElse(val -> System.out.println("First Element ::"+val),()->System.out.println("List is Empty"));
	}

}
