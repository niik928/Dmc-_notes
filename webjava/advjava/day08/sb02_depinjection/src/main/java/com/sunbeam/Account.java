/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 18, 2024
 */

package com.sunbeam;

public interface Account {
	void setAccId(int id);
	void setType(String type);
	void setBalance(double balance);
	void setAccHolder(Person accHolder);
	int getAccId();
	String getType();
	double getBalance();
	Person getAccHolder();
	void deposit(double amount);
	void withdraw(double amount);
}
