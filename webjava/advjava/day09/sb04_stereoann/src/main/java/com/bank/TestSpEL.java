/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 19, 2024
 */

package com.bank;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TestSpEL {
	@Value("#{acc.accId}")
	private int accId;
	@Value("#{acc.balance}")
	private double accBalance;
	@Value("#{acc}")
	private Account acc;
	
	public void printInfo() {
		System.out.println("Acc Id: " + this.accId);
		System.out.println("Acc Balance: " + this.accBalance);
		System.out.println("Account: " + acc);
	}
}
