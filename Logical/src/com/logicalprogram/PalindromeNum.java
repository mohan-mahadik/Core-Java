package com.logicalprogram;

public class PalindromeNum {

	public static void main (String[]args) {
		int no = 1234
				;
		int revNo = 0 ;
		
		int temp = no ;
		
		while(temp != 0) {
			int rem = temp%10;
			revNo = revNo*10+rem;
			temp = temp/10 ;
		}
		System.out.println(no);
		System.out.println(revNo);
		
		if(no == revNo) {
			System.out.println("Palindrome Number..");
		}else {
			System.out.println("Not a Palindrome Number..");
		}
	}
}
