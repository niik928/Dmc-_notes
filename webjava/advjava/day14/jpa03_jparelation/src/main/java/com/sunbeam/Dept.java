/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 25, 2024
 */

package com.sunbeam;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="dept")
public class Dept {
	@Id
	@Column(name = "deptno")
	private int deptid; 
	private String dname;
	private String loc;
	@OneToMany(mappedBy = "dept")
	private List<Emp> empList;
	
	public Dept() {
	}
	public Dept(int deptid, String dname, String loc) {
		this.deptid = deptid;
		this.dname = dname;
		this.loc = loc;
	}
	public int getDeptid() {
		return deptid;
	}
	public void setDeptid(int deptid) {
		this.deptid = deptid;
	}
	public String getDname() {
		return dname;
	}
	public void setDname(String dname) {
		this.dname = dname;
	}
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	public List<Emp> getEmpList() {
		return empList;
	}
	public void setEmpList(List<Emp> empList) {
		this.empList = empList;
	}
	@Override
	public String toString() {
		return "Dept [deptid=" + deptid + ", dname=" + dname + ", loc=" + loc + "]";
	}
}
