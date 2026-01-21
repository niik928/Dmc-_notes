package com.sunbeam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Sb05AutowiringApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Sb05AutowiringApplication.class, args);
	}

	@Autowired
	private NotificationServiceClient client;
	
	@Override
	public void run(String... args) throws Exception {
		client.notifyUser("ghule.nilesh@gmail.com", "Hello, Nilesh! Enjoy your day!!");
		System.out.println("Mail sent...");
	}
}
