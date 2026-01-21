package com.sunbeam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sunbeam.daos.BookDao;

@SpringBootApplication
public class Sb07JdbcbookshopApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Sb07JdbcbookshopApplication.class, args);
	}

	@Autowired
	private BookDao bookDao;
	
	@Override
	public void run(String... args) throws Exception {
		List<String> subjects = bookDao.findAllSubjects();
		System.out.println(subjects);
	}
}
