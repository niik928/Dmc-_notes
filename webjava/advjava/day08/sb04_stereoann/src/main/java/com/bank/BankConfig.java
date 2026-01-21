/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 18, 2024
 */

package com.bank;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@ComponentScan("com.bank")
@Configuration
public class BankConfig {
	@Bean
	public Account acc() {
		Account a = new AccountImpl(101, "Saving", 5000.0);
		return a;
	}
}
