package com.sunbeam;
import java.util.Scanner;

enum Arithmetic 
{
	EXIT , ADDITION,SUBTRACTION,MULTIPLICATION,DIVISION,MODULUS
}
/* 
//enums are objects not int 
public class Program04{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter two numbers: ");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		int result;
		Arithmetic[] arithValues = Arithmetic.values(); 
		
		for (Arithmetic ar : arithValues) {
			System.out.println(ar.ordinal()+ ". " +ar.name());
		}
		System.out.println("Enter the choice ");
		int index = sc.nextInt(); 
		
		Arithmetic choice = arithValues[index]; 
		
		switch (choice) {
		case ADDITION:
			result = num1 + num2;
			System.out.println("Result: " + result);
			break;
		case SUBTRACTION:
			result = num1 - num2;
			System.out.println("Result: " + result);
			break;
		case MULTIPLICATION:
			result = num1 * num2;
			System.out.println("Result: " + result);
			break;
		case DIVISION:
			result = num1 / num2;
			System.out.println("Result: " + result);
			break;
		case MODULUS: 
			result = num1 % num2; 
			System.out.println("Result: " + result);
			break;
		}
	}
}
*/ 
//enums are objects not int 
public class Program04{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter two numbers: ");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		int result;
		Arithmetic[] arithValues = Arithmetic.values(); 
		
		for (Arithmetic ar : arithValues) {
			System.out.println(ar.ordinal()+ ". " +ar.name());
		}
		System.out.println("Enter the choice ");
		String option = sc.next(); 
		
		Arithmetic choice = Arithmetic.valueOf(option);  
		
		switch (choice) {
		
		case EXIT: 
			System.exit(0);
			break;
		case ADDITION:
			result = num1 + num2;
			System.out.println("Result: " + result);
			break;
		case SUBTRACTION:
			result = num1 - num2;
			System.out.println("Result: " + result);
			break;
		case MULTIPLICATION:
			result = num1 * num2;
			System.out.println("Result: " + result);
			break;
		case DIVISION:
			result = num1 / num2;
			System.out.println("Result: " + result);
			break;
		case MODULUS: 
			result = num1 % num2; 
			System.out.println("Result: " + result);
			break;
		}
	}
}









