package com.sunbeam;
class Person{
	String name; 
	int age; 
	public Person() {
		// TODO Auto-generated constructor stub
	}
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public void showRecord( ) {
		System.out.println("Name : "+this.name);
		System.out.println("Age : "+this.age);
	}
	
}
class Employee extends Person{
	int empid; 
	float salary; 
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(String name , int age , int empid, float salary) {
		super(name, age); 
		this.empid = empid;
		this.salary = salary;
	}
	public void displayRecord( ) {
		super.showRecord();
		System.out.println("empid : "+this.empid);
		System.out.println("Salary : "+this.salary);
	}
	
}
public class Program {
	public static void main(String[] args) {
		Person p = new Employee("Sandeep", 31, 1, 10000.00f); // upcasting 
		//System.out.print(p.name);
		//System.out.println(p.age);
		//System.out.println(p.empid);// not ok 
		//System.out.println(p.salary); // not ok 
		
		Employee emp = (Employee) p;//downcasting 
		System.out.println(emp.age);
		System.out.println(emp.name);
		System.out.println(emp.empid);
		System.out.println(emp.salary);
		
		//Person p2 = new Person("Akash", 31);
		//Employee emp2 = (Employee) p2; // NOT OK 
	}
	public static void main3(String[] args) {
		Employee emp = new Employee("Rahul", 31, 1, 10000.00f);
//		System.out.println(emp.name);
//		System.out.println(emp.age);
//		System.out.println(emp.empid);
//		System.out.println(emp.salary);
		
		//Person p = (Person)emp;//upcasting
		Person p = emp;//upcasting
		System.out.println(p.age);
		System.out.println(p.name);
	}
	public static void main2(String[] args) {
		Employee emp = new Employee("Rahul", 31, 1, 10000.00f); 
		//emp.displayRecord();
		System.out.println(emp.name);
		System.out.println(emp.age);
		System.out.println(emp.empid);
		System.out.println(emp.salary);
	}
	public static void main1(String[] args) {
		Person p = new Person("Akash", 31); 
		//p.showRecord();
		System.out.println(p.age);
		System.out.println(p.name);
	}

}
