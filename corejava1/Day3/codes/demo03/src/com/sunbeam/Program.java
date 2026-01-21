package com.sunbeam;

public class Program {

	public static void main(String[] args) {
		Human[ ] arr = new Human[4]; 
		
		arr[0] = new Human(31, 70, 170);
		arr[1] = new Human(32, 72, 171);
		arr[2] = new Human(33, 73, 172);
		arr[3] = new Human(34, 74, 173);
		
		for (int i = 0; i < arr.length; i++) {
			 arr[i].display();
			
		}
		
	}

}
