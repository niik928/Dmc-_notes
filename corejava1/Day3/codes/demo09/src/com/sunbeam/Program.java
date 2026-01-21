package com.sunbeam;

public class Program {
	private static double arraySum(double... arr) {
		double total = 0.0; 
		for (int i = 0; i < arr.length; i++) {
			total = total + arr[i]; 
			
		}
		return total; 
		
	}
	private static void print(Object... arr) {
		 for (int i = 0; i < arr.length; i++) {
			System.out.println(" " + arr[i]);
			
		}
		
	}
	public static void main(String[] args) {
		double r1 = arraySum(1.1,2.2,3.3);
		System.out.println("r1 : "+r1);
		
		double r2 = arraySum(1.1,2.1); 
		System.out.println("r1 : "+r2);
		
		print(10,11.1,"Hello"); 
	}

	

	

	

}

/* 
public class Program {
	private static double arraySum(double[] arr) {
		double total = 0.0; 
		for (int i = 0; i < arr.length; i++) {
			total = total + arr[i]; 
			
		}
		return total; 
		
	}	
	public static void main(String[] args) {
		double[ ] arr1 = {1.1 , 2.1 , 3.1}; // named array 
		double res = arraySum(arr1); 
		System.out.println("res : " +res);
		
		double[ ] arr2 = {1.1 , 2.2 , 3.2}; // named array
		res = arraySum(arr2); 
		System.out.println("res : " +res);
		
		res = arraySum(new double[] {1.1,2.2,3.3,4.4}); // anonymous array  
		System.out.println("res : " +res);
	}

	

	

	

}
*/ 


/* 
public class Program {
	private static void sum(int a, int b) {
		int r = a + b; 
		System.out.println("r " +r);
		
	}
	private static void sum(int a, int b , int c) {
		int r = a + b + c ; 
		System.out.println("r " +r);
		
	}
	private static void sum(int a, int b , int c , int d) {
		int r = a + b + c + d; 
		System.out.println("r " +r);
		
	}
	public static void main(String[] args) {
		sum(10,20);
		sum(10,20,30); 
		sum(10,20,30,40); 

	}

	

}
*/ 
