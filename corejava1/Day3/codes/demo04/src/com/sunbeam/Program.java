package com.sunbeam;

import java.util.Arrays;

/*
 		Arrays is class available in java java.util 
 		There are many helper methods available in Arrays class 
 		They are static methods 
 		They are called on classname 
  
 */
public class Program {

	public static void main(String[] args) {
		int[ ] arr = {33,44,11,6,12}; 
		
		System.out.println(Arrays.toString(arr));
		
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		

	}

}
