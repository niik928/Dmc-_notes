package com.sunbeam;
//Super type and sub type are interfaces then it is called interface inheritance.
//Multiple  Interface inheritance 
interface A{
	int num1 = 10; 
	int num4 = 40; 
	int num5 = 70; 
}
interface B{
	int num2 = 20; 
	int num4 = 50; 
	int num5 = 80; 
}
interface C extends A , B{
	int num3 = 30; 
	int num4 = 60; 
}
public class Program {

	public static void main(String[] args) {
		System.out.println("num3 : "+C.num3);
		System.out.println("num3 : "+C.num4);
		System.out.println("num1 : "+C.num1);
		System.out.println("num3 : "+C.num3);
		//System.out.println("num5 : "+C.num5); // Ambiguity error 
	}
	public static void main2(String[] args) {
		System.out.println("num2 : "+B.num2);
		System.out.println("num4 : "+B.num4);
		System.out.println("num5 : "+B.num5);
	}
	public static void main1(String[] args) {
		System.out.println("num1 : "+A.num1);
		System.out.println("num4 : "+A.num4);
		System.out.println("num5 : "+A.num5);

	}

}
