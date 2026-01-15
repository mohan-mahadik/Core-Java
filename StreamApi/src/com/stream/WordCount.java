package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Q.17 How to count each element/word from the String ArrayList in Java8?

public class WordCount {

	public static void main(String[] args) {

		List<String> words  =  Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
		Map<String,Long> wordCount = words.stream()
				.collect(Collectors.groupingBy(word -> word,Collectors.counting()));
		
		//wordCount.forEach(word , count) {
			
		//	System.out.println(word +":"+count);
	//	}
		

        // Print result
        wordCount.forEach((word, count) ->
                System.out.println(word + ": " + count));
      //  wordCount.forEach(word,count) ->
        //System.out.println(word + ": " + count));

	}

}
