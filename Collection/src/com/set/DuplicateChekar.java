package com.set;

import java.util.HashSet;
import java.util.Set;

public class DuplicateChekar {

	public static boolean containsDuplicate(int[]nums) {
		Set<Integer> seen = new HashSet<>();
		for(int num : nums) {
			if(!seen.add(num)) {
				return true ; // Duplicate found 
			}
		}
		return false ; // All elements are unique
		
		
	}
		public static void main(String[] args) {
			int [] nums = {1,2,3,4,5};
			System.out.println(containsDuplicate(nums));
		}

}
