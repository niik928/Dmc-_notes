/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 18, 2024
 */

package com.bank;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sunbeam.Account;
import com.sunbeam.AccountImpl;
import com.sunbeam.Person;
import com.sunbeam.PersonImpl;

@Configuration
public class BankConfig {

	@Bean
	public Person p2() {
		Person p = new PersonImpl();
		p.setName("Nitin");
		p.setAge(45);
		return p;
	}
	@Bean
	public Account a3() {
		Account a = new AccountImpl();
		a.setAccId(303);
		a.setType("Saving");
		a.setBalance(10000);
		a.setAccHolder(p2());
		return a;
	}
	
	@Bean
	public Account a4() {
		Account a = new AccountImpl(404, "Current", 400000.0, p2());
		return a;
	}

	@Bean
	public Account a5(@Qualifier("p1") Person p) {
		Account a = new AccountImpl(505, "FixedDeposit", 300000.0, p);
		return a;
	}
}





