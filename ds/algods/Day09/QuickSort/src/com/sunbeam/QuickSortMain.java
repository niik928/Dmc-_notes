package com.sunbeam;

import java.util.Arrays;

public class QuickSortMain {
	
	public static void quickSort(int arr[], int left, int right) {
		//1. stop if partition has single element or invalid partition
		if(left >= right)
			return;
		//2. select pivot element from array -- arr[left]
		//int pivot = arr[left];
		//3. arrange smaller elements on left side and greater elements on right side of pivot
		int i = left, j = right;
		while(i < j) {
			// find greater element than pivot from left side
			for( ; i <= right && arr[i] <= arr[left] ; i++);
			// find less or equal element than pivot from right side
			for( ; arr[j] > arr[left] ; j--);
			// if i and j are not crossed, swap ith and jth element
			if(i < j) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		// if i and j are crossed , then  swap jth element with pivot
		int temp = arr[j];
		arr[j] = arr[left];
		arr[left] = temp;
		//4. sort left and right partition of pivot individually
		quickSort(arr, left, j-1);
		quickSort(arr, j+1, right);
	}

	public static void main(String[] args) {
		int arr[] = {66, 33, 99, 11, 77, 22, 55, 66, 88};
		
		System.out.println("Array before sort : " + Arrays.toString(arr));

		quickSort(arr, 0, arr.length-1);
		
		System.out.println("Array after sort : " + Arrays.toString(arr));
	}

}




