package com.sunbeam;

import java.util.Scanner;

public class BinarySearchMain {
	
	public static int binarySearch(int arr[], int key) {
		int left = 0, right = arr.length-1, mid;
		while(left <= right) {
			//2. find middle element of array
			mid = (left + right) / 2;
			//3. compare key with middle element
			if(key == arr[mid])
				//4. if key is matching, return mid
				return mid;
			//5. if key is less than middle element, then search it into left partition
			if(key < arr[mid])
				right = mid - 1;
			//6. if key is greater than middle element, then search it into right partition
			else
				left = mid + 1;
		}
		//7. if key is not found, return -1
		return -1;
	}
	
	public static int binarySearch(int arr[], int key, int left, int right) {
		// stop if partition is invalid
		if(left > right)
			return -1;
		//2. find middle element of array
		int mid = (left + right) / 2;
		//3. compare key with middle element
		if(key == arr[mid])
			//4. if key is matching, return mid
			return mid;
		//5. if key is less than middle element, then search it into left partition
		if(key < arr[mid])
			return binarySearch(arr, key, left, mid - 1);
		//6. if key is greater than middle element, then search it into right partition
		else
			return binarySearch(arr, key, mid + 1, right);
	}

	public static void main(String[] args) {
		int arr[] = {11, 22, 33, 44, 55, 66, 77, 88, 99};
		
		Scanner sc = new Scanner(System.in);
		//1. take key from user
		System.out.print("Enter key to be searched : ");
		int key = sc.nextInt();
		
		int index = binarySearch(arr, key);
		if(index == -1)
			System.out.println("Key is not found");
		else
			System.out.println("Key is found at index : " + index);
		
		sc.close();

	}

}
