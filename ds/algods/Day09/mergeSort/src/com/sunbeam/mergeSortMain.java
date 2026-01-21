package com.sunbeam;

import java.util.Arrays;

public class mergeSortMain {
	
	public static void mergeSort(int arr[], int left, int right) {
		//1. stop if partition is invalid or partition has single element
		if(left >= right)
			return;
		//2. divide array into two parts (find mid of array)
		int mid = (left + right) / 2;
		//3. sort both partitions individually
		mergeSort(arr, left, mid);
		mergeSort(arr, mid+1, right);
		//4. merge sorted partitions into temp array
		int size = right - left + 1;
		int temp[] = new int[size];
		int i = left, j = mid + 1, k = 0;
		while(i <= mid && j <= right) {
			if(arr[i] < arr[j]) {
				temp[k] = arr[i];
				k++;
				i++;
			}else {
				temp[k] = arr[j];
				k++;
				j++;
			}
		}
		// add remaining elements of left partition into temp array
		while(i <= mid) {
			temp[k] = arr[i];
			k++;
			i++;
		}
		// add remaining elements of right partition into temp array
		while(j <= right) {
			temp[k] = arr[j];
			k++;
			j++;
		}
		//5. overwrite temp array into original array
		for(i = 0 ; i < size ; i++)
			arr[left + i] = temp[i];
	}

	public static void main(String[] args) {
		
		int arr[] = {6, 1, 9, 7, 3, 8, 2, 4, 5};
		
		System.out.println("Array before sort : " + Arrays.toString(arr));

		
		mergeSort(arr, 0, arr.length - 1);
		
		System.out.println("Array after sort : " + Arrays.toString(arr));
	}

}
