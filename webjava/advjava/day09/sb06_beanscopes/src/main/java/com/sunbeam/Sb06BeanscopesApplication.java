package com.sunbeam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Sb06BeanscopesApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Sb06BeanscopesApplication.class, args);
	}
	
	@Autowired
	private ApplicationContext ctx;
	
	@Override
	public void run(String... args) throws Exception {
		Box b1a = (Box) ctx.getBean("b1");
		Box b1b = (Box) ctx.getBean("b1");
		System.out.println("b1a same as b1b: " + (b1a == b1b));
		Box b2a = (Box) ctx.getBean("b2");
		Box b2b = (Box) ctx.getBean("b2");
		System.out.println("b2a same as b2b: " + (b2a == b2b));
		Outer1 obj1 = ctx.getBean(Outer1.class);
		Outer1 obj2 = ctx.getBean(Outer1.class);
	}
}
