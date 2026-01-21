/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 16, 2024
 */

package com.sunbeam;

public class CapNameBean {
	private String uname;
	private String capName;

	public CapNameBean() {
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getCapName() {
		return capName;
	}

	public void setCapName(String capName) {
		this.capName = capName;
	}
	
	public void convert() {
		this.capName = this.uname.toUpperCase();
	}
}
