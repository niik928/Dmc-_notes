package com.sunbeam;

import java.time.LocalDate;

class Date implements Cloneable {
	private int day;
	private int month;
	private int year;

	public Date() {
		LocalDate ld = LocalDate.now();
		this.day = ld.getDayOfMonth();
		this.month = ld.getMonthValue();
		this.year = ld.getYear();

	}

	public Date(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}

	public int getDay() {
		return day;
	}

	public void setDay(int day) {
		this.day = day;
	}

	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	@Override
	protected Date clone() throws CloneNotSupportedException {
		Date other = (Date) super.clone();
		return other;
	}

	@Override
	public String toString() {
		return "Date [day=" + day + ", month=" + month + ", year=" + year + "]";
	}

}

class Employee implements Cloneable {
	private String name;
	private int empid;
	private float salary;
	private Date joinDate;

	public Employee(String name, int empid, float salary, int day, int month, int year) {
		this.name = name;
		this.empid = empid;
		this.salary = salary;
		this.joinDate = new Date(day, month, year);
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

	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	public Date getJoinDate() {
		return joinDate;
	}

	public void setJoinDate(Date joinDate) {
		this.joinDate = joinDate;
	}

	@Override
	protected Employee clone() throws CloneNotSupportedException {
		Employee other = (Employee) super.clone();
		other.joinDate = this.joinDate.clone();
		return other;

	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", empid=" + empid + ", salary=" + salary + ", joinDate=" + joinDate + "]";
	}

}

public class Program {

	public static void main(String[] args) throws CloneNotSupportedException {
		Employee emp1 = new Employee("Aditya", 1, 1000.0f, 1, 1, 2005);
		Employee emp2 = emp1.clone();

		emp2.setName("Rahul");
		emp2.setEmpid(2);
		emp2.setSalary(1000.00f);

		Date joinDate = emp2.getJoinDate();
		joinDate.setDay(1);
		joinDate.setMonth(1);
		joinDate.setYear(2006);

		System.out.println(emp1.toString());
		System.out.println(emp2.toString());

	}

}
