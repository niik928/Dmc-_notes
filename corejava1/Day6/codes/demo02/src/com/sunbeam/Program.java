package com.sunbeam;

class Employee {
	private String name;
	private int empod;
	private float salary;

	public Employee(String name, int empod, float salary) {
		super();
		this.name = name;
		this.empod = empod;
		this.salary = salary;
	}

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getEmpod() {
		return empod;
	}

	public void setEmpod(int empod) {
		this.empod = empod;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", empod=" + empod + ", salary=" + salary + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (obj != null) {
			Employee other = (Employee) obj;
			if(other.empod == this.empod)
				return true;  
		}
		return false; 

	}

}

public class Program {
	public static void main(String[] args) {
		Employee emp1 = new Employee("Aditya", 1, 10000.0f);
		Employee emp2 = new Employee("Aditya", 1, 10000.0f);
		if (emp1.equals(emp2))
			System.out.println("equal");
		else
			System.out.println("not equal");
	}

	public static void main2(String[] args) {
		Employee emp1 = new Employee("Aditya", 1, 10000.0f);
		Employee emp2 = new Employee("Aditya", 1, 10000.0f);
		if (emp1.equals(emp2))
			System.out.println("equal");
		else
			System.out.println("not equal");
	}

	public static void main1(String[] args) {
		Employee emp1 = new Employee("Aditya", 1, 10000.0f);
		Employee emp2 = new Employee("Aditya", 1, 10000.0f);
		if (emp1 == emp2)
			System.out.println("equal");
		else
			System.out.println("not equal");

	}

}
