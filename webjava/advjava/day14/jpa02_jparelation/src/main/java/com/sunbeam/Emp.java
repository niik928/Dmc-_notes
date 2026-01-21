/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 25, 2024
 */

package com.sunbeam;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "emp")
public class Emp {
	@Id
	private int empno;
	private String ename;
	private double sal;
	@ManyToOne
	//@ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	//@ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
	//@ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE, CascadeType.REFRESH, CascadeType.DETACH})
	//@ManyToOne(fetch = FetchType.EAGER)
	//@ManyToOne(fetch = FetchType.LAZY),
	@JoinColumn(name="deptno") // FK column name in "emp" table
	private Dept dept;
	public Emp() {
	}
	public Emp(int empno, String ename, double sal, Dept dept) {
		this.empno = empno;
		this.ename = ename;
		this.sal = sal;
		this.dept = dept;
	}
	public int getEmpno() {
		return empno;
	}
	public void setEmpno(int empno) {
		this.empno = empno;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
	public Dept getDept() {
		return dept;
	}
	public void setDept(Dept dept) {
		this.dept = dept;
	}
	@Override
	public String toString() {
		return "Emp [id=" + empno + ", ename=" + ename + ", sal=" + sal + ", dept=" + dept + "]";
	}
}
