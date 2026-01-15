package com.logicalprogram;

public class SwapNumber {

	public static void main(String [] args) {
		int a = 10 ;
		int b = 20 ;
		
		a = a + b ; // 10 +20 =30, a = 30
		b = a - b ;// 30-20 =10 , b = 10
		
		
		a = a - b ; // a =30-10 ,a = 20
		
		System.out.println("a = "+a);
		System.out.println("b = "+b);
		
	}
}
