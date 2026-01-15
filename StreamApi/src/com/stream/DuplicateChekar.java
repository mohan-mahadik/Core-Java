package com.stream;
// Q.12 Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.


import java.util.Arrays;
import java.util.stream.Collectors;

public class DuplicateChekar {


		public static boolean containsDuplicate(int [] nums) {
			return Arrays.stream(nums).boxed().collect(Collectors.toSet()).size()<nums.length; // .collect(Collectors.toSet())
		}
	public static void main(String[] args) {
		int[] nums = {1,2,3,4,1};
		System.out.println(containsDuplicate(nums));
	}

}
