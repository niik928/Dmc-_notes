package com.sunbeam;

public class Employee {
	private String name;
	private int age;
	private int empid;
	private double salary;

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(String name, int age, int empid, double salary) {
		super();
		this.name = name;
		this.age = age;
		this.empid = empid;
		this.salary = salary;
	}

	public void printRecord() {
		System.out.println("Name : " + this.name);
		System.out.println("Age : " + this.age);
		System.out.println("Empid : " + this.empid);
		System.out.println("Salary : " + this.salary);
	}
}