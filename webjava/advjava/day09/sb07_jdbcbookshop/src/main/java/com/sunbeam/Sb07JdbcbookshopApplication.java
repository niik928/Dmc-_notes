package com.sunbeam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Sb07JdbcbookshopApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Sb07JdbcbookshopApplication.class, args);
	}
	
	@Autowired
	private BookDao bookDao;
	
	@Override
	public void run(String... args) throws Exception {
	//	Book bk = new Book(0, "Atlas Shrugged", "Ayn Rand", "Novel", 654.30);
	//	int cnt = bookDao.save(bk);
	//	System.out.println("Books Saved: " + cnt);
	
		List<Book> list = bookDao.findBySubject("C");
		for (Book b : list)
			System.out.println(b);
	}
}
