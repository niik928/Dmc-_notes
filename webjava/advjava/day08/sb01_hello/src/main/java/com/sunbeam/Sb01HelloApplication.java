package com.sunbeam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Sb01HelloApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Sb01HelloApplication.class, args);
	}

	@Autowired
	private ApplicationContext ctx;
	
	@Override
	public void run(String... args) throws Exception {
		BoxImpl b2 = (BoxImpl)ctx.getBean("b2");
		System.out.println("b2 Volume: " + b2.calcVolume());
	}
	
	@Bean
	public BoxImpl b2() {
		BoxImpl b = new BoxImpl(10, 8, 6);
		return b;
	}
}
