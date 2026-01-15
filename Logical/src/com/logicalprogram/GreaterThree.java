package com.logicalprogram;

public class GreaterThree {

	public static void main(String[] args) {

		int a = 10 , b = 20 , c = 30 ;
		if(a>b) {
			if(a>c) {
				System.out.println("a is greater than ..");
			}else {
				System.out.println(" c is greater than ..");
			}
		}
	else if (b>c){
		System.out.println("b is greater than ..");
	}else {
		System.out.println(" c is greater than ..");
	}
	}
}
