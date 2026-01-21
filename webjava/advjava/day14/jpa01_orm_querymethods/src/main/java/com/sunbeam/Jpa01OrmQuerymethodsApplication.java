package com.sunbeam;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;

@SpringBootApplication
public class Jpa01OrmQuerymethodsApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Jpa01OrmQuerymethodsApplication.class, args);
	}

	@Autowired
	private EmployeeDao dao;
	
	@Override
	public void run(String... args) throws Exception {
		/*
		List<Employee> list = dao.findAll();
		for (Employee e : list)
			System.out.println(e);
		*/
		
		/*
		int id = 7900; // may input from user using Scanner
		Optional<Employee> empOpt = dao.findById(id);
		// method 1 - check and retrieve value of Optional<> object
		if(empOpt.isPresent()) {
			Employee e = empOpt.get();
			System.out.println("Found: " + e);
		}
		else
			System.out.println("Employee Not Found");
		// method 2 - get value of Optional<> object if available, otherwise get default value
		Employee e = empOpt.orElse(null);
		System.out.println("Found: " + e);
		*/
		
		/*
		Employee e = new Employee(1000, "JOHN", "MANAGER", null, null, 3500, 200.0, 40, null);
		e = dao.save(e);
		System.out.println("Saved: " + e);
		*/
		
		/*
		int id = 1000;
		if(dao.existsById(id)) {
			dao.deleteById(id);
			System.out.println("Employee Deleted");
		}
		else
			System.out.println("Employee Not Found.");
		*/
		
		/*
		List<Employee> list = dao.findByJob("MANAGER");
		for (Employee e : list)
			System.out.println(e);
		*/		

		/*
		List<Employee> list = dao.findByNameStartsWith("M");
		for (Employee e : list)
			System.out.println(e);
		*/
		
		/*
		List<Employee> list = dao.findByNameContaining("U");
		for (Employee e : list)
			System.out.println(e);
		*/
		
		/*
		List<Employee> list = dao.findByCommLessThan(800);
		for (Employee e : list)
			System.out.println(e);
		*/
		
		/*
		List<Employee> list = dao.findBySalBetween(1000.0, 2000.0);
		for (Employee e : list)
			System.out.println(e);
		*/

		/*
		// SELECT * FROM emp WHERE deptno = 10 AND sal BETWEEN 1000.0 AND 2000.0
		List<Employee> list = dao.findByDeptnoAndSalBetween(30, 1000.0, 2000.0);
		for (Employee e : list)
			System.out.println(e);
		*/

		/*
		// SELECT * FROM emp WHERE job='SALESMAN' ORDER BY sal DESC
		List<Employee> list = dao.findByJobOrderBySalDesc("SALESMAN");
		for (Employee e : list)
			System.out.println(e);
		*/
		
		List<Employee> list = dao.findAll(Sort.by("name"));
		for (Employee e : list)
			System.out.println(e);
	}
}
