package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		// int[][] arr1 = new int [3][4]; // memory will be allocated on heap section
		// int[] arr1[] = new int [3][4]; // default value is 0
		int arr1[][] = new int[3][4];

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 4; j++) {
				System.out.print(" " + arr1[i][j]);

			}
			System.out.println();

		}
		System.out.println();
		double[][] arr2 = new double[][] { { 1.2, 1.3, 1.4 }, { 2.1, 2.2, 2.3 } };

		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print("  " + arr2[i][j]);

			}
			System.out.println();

		}

		// arrays of array
		int[][] rarr = new int[4][];

		rarr[0] = new int[1];
		rarr[1] = new int[2];
		rarr[2] = new int[3];
		rarr[3] = new int[4];

		System.out.println();

		for (int i = 0; i < rarr.length; i++) {
			for (int j = 0; j < rarr[i].length; j++) {
				System.out.print(" " + rarr[i][j]);

			}
			System.out.println();

		}
		int var = 1;
		for (int i = 0; i < rarr.length; i++) {
			for (int j = 0; j < rarr[i].length; j++) {
				rarr[i][j] = var;
				var++;

			}
			System.out.println();

		}
		for (int i = 0; i < rarr.length; i++) {
			for (int j = 0; j < rarr[i].length; j++) {
				System.out.print(" " + rarr[i][j]);

			}
			System.out.println();

		}

	}

}
