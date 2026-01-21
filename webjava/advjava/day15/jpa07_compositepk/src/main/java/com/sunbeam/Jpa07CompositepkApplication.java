package com.sunbeam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Jpa07CompositepkApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Jpa07CompositepkApplication.class, args);
	}
	
	@Autowired
	private StudentDao dao;
	
	@Override
	public void run(String... args) throws Exception {
		/*
		Student s = new Student(2, 3, "Bill", 98.0);
		dao.save(s);
		System.out.println("Saved: " + s);
		*/
		
		List<Student> list = dao.findAll();
		list.forEach(System.out::println);
	}
}
