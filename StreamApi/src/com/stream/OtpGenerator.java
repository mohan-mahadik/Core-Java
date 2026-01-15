package com.stream;

import java.util.Random;
import java.util.stream.IntStream;

public class OtpGenerator {

	public static void main(String[]args) {
		int otpLength = 5 ;
		Random random = new Random();
		
		String otp = IntStream.range(0, otpLength)
				.map(i ->random.nextInt(10))
				.mapToObj(String::valueOf)
				.reduce("", String::concat);
		System.out.println("Generated OTP :"+otp);
	}
}