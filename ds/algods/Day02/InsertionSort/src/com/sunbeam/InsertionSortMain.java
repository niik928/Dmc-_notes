package com.sunbeam;

import java.util.Arrays;

public class InsertionSortMain {
	
	public static void insertionSort(int arr[], int N) {
		//1. pick elements of array one by one (repeat N-1 times)
		for(int i = 1 ; i < N ; i++) {
			//2. take backup of ith element into temp (picking element into temp)
			int temp = arr[i];
			int j;
			//3. compare all left neighbours one by one with picked element
			for(j = i - 1 ; j >= 0 ; j--) {
				//4. if left neighbour is greater than picked element
				if(arr[j] > temp)
					//5. move left neighbour one position ahead
					arr[j+1] = arr[j];
				else
					break;
			}
			//6. insert picked element at its appropriate position
			arr[j+1] = temp;
		}
	}

	public static void main(String[] args) {
		int arr[] = {55, 44, 22, 66, 11, 33};
		
		
		System.out.println("Array before sort : " + Arrays.toString(arr));

		
		insertionSort(arr, arr.length);
		
		System.out.println("Array after sort : " + Arrays.toString(arr));
	}

}
