package com.sunbeam;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		int[] arr1 = new int[5];

		int[] arr2 = new int[] { 1, 2, 3, 4 };

		int[] arr3 = { 1, 2, 3, 4 };

		for (int i = 0; i < arr3.length; i++) {
			System.out.println("" + arr3[i]);

		}

		double[] arr4 = new double[3];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array elemens :: ");
		for (int i = 0; i < arr4.length; i++) {
			arr4[i] = sc.nextDouble();

		}
		double res = Program.arraySum(arr4);
		System.out.println("Res : " +res);

	}

	public static double arraySum(double[] arr4) {
		double total = 0.0; 
		for (int i = 0; i < arr4.length; i++) {
			 total = total + arr4[i]; 
			
		}
		return total;
		
		 
	}

}
