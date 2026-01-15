package com.stream;
// Q.13 How will you get the current date and time using Java 8 Date and Time API?

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;

public class DateAndTimeApi {

	public static void main(String[] args) {

		LocalDate currentDate = LocalDate.now();
		System.out.println("Current Date ::"+currentDate);
		
		LocalTime currentTime = LocalTime.now();
		System.out.println("Current Time::"+currentTime);
		
		LocalDateTime currentdatetime = LocalDateTime.now();
		System.out.println(" Current Date and Time ::"+currentdatetime);//ZonedDateTime 
		
		ZonedDateTime  zoneddatetime = ZonedDateTime.now();
		System.out.println("Current Date Time With Zone ::"+zoneddatetime);
	}

}
