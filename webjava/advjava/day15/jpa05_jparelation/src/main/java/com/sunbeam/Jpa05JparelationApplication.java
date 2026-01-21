package com.sunbeam;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Jpa05JparelationApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Jpa05JparelationApplication.class, args);
	}

	@Autowired
	private EmpDao empDao;
	
	@Override
	public void run(String... args) throws Exception {
		Optional<Emp> oe = empDao.findById(7900);
		if(oe.isPresent()) {
			Emp e = oe.get();
			System.out.println("Found: " + e);
			System.out.println("Address: " + e.getAddr());
		}
		else
			System.out.println("Emp Not Found");
	}
}
