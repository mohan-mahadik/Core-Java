package com.stream;

import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AlphaNumericotp {

	public static void main (String[]args) {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		int otpLength = 6 ;
		Random random = new Random();
		
		String otp = IntStream
				.range(0, otpLength)
				.map(i -> random.nextInt(chars.length()))
				.mapToObj(chars::charAt)
				.map(String::valueOf)
				.collect(Collectors.joining());
		System.out.println("OTP :"+otp);
	}
}
