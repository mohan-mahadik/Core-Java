package com.logicalprogram;

public class FactByRecursion {

	static int fact = 1 ;
	public static void main(String[] args) {

		int no = 4 ;
		
		FactByRecursion FactByRecursion = new FactByRecursion();
		FactByRecursion.calcFact(no);
		System.out.println("factorial of "+no+" is "+fact);
		
	}

	void calcFact(int no) {
		if(no >= 1) {
			fact = fact*no;
			calcFact(no-1);
		}
	}
}
