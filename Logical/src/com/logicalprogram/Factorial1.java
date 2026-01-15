package com.logicalprogram;

import java.util.Scanner;

public class Factorial1 {

	public static void main(String[] args) {

		Scanner s  = new Scanner(System.in);
		System.out.println("Enter number ..");
		
		int no = s.nextInt();
		int fact = 1 ;
		
		for(int i = 1 ; i <= no ; i++) {
			fact = fact * i ;
		}
		/*
		 for(int i = no ; i >= 1 ; i--){
		 fact = fact*i;
		 }
		 System.out.println("factorial of "+no+" is "+fact);
	
		 */
		System.out.println("factorial of "+no+" is "+fact);
	}

}
