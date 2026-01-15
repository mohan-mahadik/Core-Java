package com.array;

public class EvenOddIndexElements {

	public static void main(String[] args) {

		String [] elements = {"java","selenium","Testing","Maven","Jenkins","Docker"};
		System.out.println("Even Index Elements");
		
		for(int i = 0 ; i < elements.length; i+=2) {
			System.out.println(elements[i]+" ");
		}
		
		System.out.println("Odd index elements :");
		
		for(int i = 1 ; i < elements.length; i+=2) {
			System.out.println(elements[i]+" ");
		}
	}

}
