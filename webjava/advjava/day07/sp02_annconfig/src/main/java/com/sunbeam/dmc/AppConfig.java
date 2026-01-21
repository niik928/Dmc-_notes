/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 17, 2024
 */

package com.sunbeam.dmc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	// bean definitions
	
	@Bean
	public BoxImpl b1() {
		// setter based bean definition
		BoxImpl b = new BoxImpl();
		b.setLength(5);
		b.setBreadth(4);
		b.setHeight(3);
		return b;
	}

	@Bean
	public BoxImpl b2() {
		// constructor based bean definition
		BoxImpl b = new BoxImpl(10, 8, 6);
		return b;
	}
}
