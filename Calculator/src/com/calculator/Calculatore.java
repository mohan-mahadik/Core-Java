package com.calculator;
import java.util.Scanner;
public class Calculatore {
	public static void main(String[] args) {
 
		String yn ;
		do {
			Scanner s = new Scanner(System.in);
			System.out.println("Enter First No .");
			int no1 = s.nextInt();
			System.out.println("Enter Second No .");
			int no2 = s.nextInt();
			System.out.println("select symbol (+,-,*,/)");
			String sym =s.next();
			int res;
			switch(sym) {
			case "+" : res = no1+no2 ;
			          System.out.println("Addition ::"+res);
			          break ;
			case "-" : res = no1-no2;
			          System.out.println("Subtraction ::"+res);
			          break;
			case "*" : res = no1*no2;
			          System.out.println("Multiplication ::"+res);
			          break;
			case "/" : res = no1/no2;
			          System.out.println("Division ::"+res);
			          break;
			default : System.out.println("Invalid Symbol..");
		}
			System.out.println("Do u want to continue (Press y for Yes and n for No )");
			yn = s.next();
			
		}while(yn.equals("y")|| yn.equals("Y"));
		
   }
}