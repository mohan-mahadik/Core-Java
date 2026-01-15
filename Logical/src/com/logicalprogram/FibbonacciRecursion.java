package com.logicalprogram;

public class FibbonacciRecursion {

	static int a=0,b=1,c;
	public static void main(String[] args) {

		System.out.println(a+""+b);
		FibbonacciRecursion FibbonacciRecursion = new FibbonacciRecursion();
		FibbonacciRecursion.printFib(5);
		
	}

	void printFib(int i) {
		if(i>=1) {
			c=a+b;
			System.out.println(""+c);
			a=b;
			b=c;
			printFib(i-1);
		}
	}
}
