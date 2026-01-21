package com.sunbeam;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

@SpringBootApplication
public class Jpa03JparelationApplication implements CommandLineRunner {
	public static void main(String[] args) {
		SpringApplication.run(Jpa03JparelationApplication.class, args);
	}

	@Autowired
	private DeptDao deptDao;
	
	@Transactional
	@Override
	public void run(String... args) throws Exception {
		Optional<Dept> optDept = deptDao.findById(10);
		if(optDept.isPresent()) {
			Dept d = optDept.get();
			System.out.println("Found: " + d);
			for(Emp e : d.getEmpList())
				System.out.println(e);
		}
		else
			System.out.println("Dept Not Found");
	}
}
