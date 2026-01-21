package com.sunbeam;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class RestClientApplication implements CommandLineRunner {
	public static void main(String[] args) {
		SpringApplication.run(RestClientApplication.class, args);
	}

	@Autowired
	private RestTemplate restTemplate;
	
	@Override
	public void run(String... args) throws Exception {
		//System.out.println("RestTemplate created: " + restTemplate);
		URI url = new URI("http://localhost:8080/mobiles/7");
		String resp = restTemplate.getForObject(url, String.class);
		System.out.println("Data : " + resp);
	}	
}




