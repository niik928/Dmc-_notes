package com.sunbeam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Sb01HelloApplication implements CommandLineRunner {
	public static void main(String[] args) {
		SpringApplication.run(Sb01HelloApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("Hello, Spring Boot!!");
	}
}
