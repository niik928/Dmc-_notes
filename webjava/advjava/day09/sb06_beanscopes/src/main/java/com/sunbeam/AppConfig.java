/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 19, 2024
 */

package com.sunbeam;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {
	@Scope("singleton")
	@Bean
	public Box b1() {
		BoxImpl b = new BoxImpl();
		b.setLength(5);
		b.setBreadth(4);
		b.setHeight(3);
		return b;
	}
	@Scope("prototype")
	@Bean
	public Box b2() {
		BoxImpl b = new BoxImpl(10, 8, 6);
		return b;
	}
}
