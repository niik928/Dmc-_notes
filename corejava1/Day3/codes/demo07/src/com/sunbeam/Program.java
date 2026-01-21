package com.sunbeam;

public class Program {
	
	private static void swap(int[] arr) {
		int t = arr[0]; 
		arr[0] = arr[1]; 
		arr[1] = t;  
		
	}
	public static void main(String[] args) {
		
		int[] a = {10 ,20}; 
		
		System.out.println(" a : " + a[0] + " b : " + a[1]);
		
		swap(a);  
		
		System.out.println(" a : " + a[0] + " b : " + a[1]);
	}

	

	

}