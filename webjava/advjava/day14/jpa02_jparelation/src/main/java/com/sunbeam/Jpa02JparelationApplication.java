package com.sunbeam;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

@SpringBootApplication
public class Jpa02JparelationApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Jpa02JparelationApplication.class, args);
	}

	@Autowired
	private EmpDao dao;
	
	@Transactional
	@Override
	public void run(String... args) throws Exception {
		/*
		Optional<Emp> eo = dao.findById(7900);
		if(eo.isPresent()) {
			Emp e = eo.get();
			System.out.println("Found: " + e);
		}
		else
			System.out.println("Emp Not Found");
		*/

		/*
		// add new emp "JOHN" in dept 40
		// step 1: create dept object with dept id or find dept from db using DeptDao
		Dept d = new Dept();
		d.setDeptid(40);
		// step 2: create emp object with given dept object
		Emp e = new Emp(1000, "JOHN", 2500.0, d );
		// step 3: save emp object into db using EmpDao
		e = dao.save(e);
		System.out.println("Employeed Saved: " + e);
		*/
		
		/*
		// update emp "1000"
		// step 1: create dept object with dept id or find dept from db using DeptDao
		Dept d = new Dept();
		d.setDeptid(40);
		// step 2: create emp object with given dept object
		Emp e = new Emp(1000, "JOHN GALT", 2800.0, d );
		// step 3: save emp object into db using EmpDao
		e = dao.save(e);
		System.out.println("Employeed Saved: " + e);
		*/
		
		/*
		Optional<Emp> eo = dao.findById(1000);
		if(eo.isPresent()) {
			Emp e = eo.get();
			dao.delete(e);
			System.out.println("Employee Deleted: " + e);
		}
		else
			System.out.println("Employee Not Found.");
		*/

		/*
		Optional<Emp> eo = dao.findById(7900);
		Emp e = eo.orElse(null);
		System.out.println("Found Emp Id: " + e.getEmpno());
		System.out.println("Found Emp Name: " + e.getEname());
		System.out.println("Found Emp Sal: " + e.getSal());
		System.out.println("Found Emp DeptNo: " + e.getDept().getDeptid());
		System.out.println("Found Emp DeptName: " + e.getDept().getDname());
		System.out.println("Found Emp DeptLoc: " + e.getDept().getLoc());
		
		// If fetch type = EAGER,
		 	// when emp is findById(), it will execute a JOIN query to fetch emp as well as dept info.
		 	// now we can access both table info (without reconnecting to db)
		// If fetch type = LAZY,
		  	// when emp is findById(), it will execute a query to fetch only emp details.
		  	// later when dept details are accessed, then a new query is executed to fetch dept details. 
		*/
	
		/*
		// add new emp "JACK" in dept 50
		// step 1: create dept object with dept id or find dept from db using DeptDao
		Dept d = new Dept(50, "SECURITY", "KASHMIR");
		// step 2: create emp object with given dept object
		Emp e = new Emp(1500, "JACK", 2500.0, d );
		// step 3: save emp object into db using EmpDao
		e = dao.save(e);
		System.out.println("Employeed Saved: " + e);
		*/

		/*
		// update emp "1500" and dept "50"
		// step 1: create dept object with dept id or find dept from db using DeptDao
		Dept d = new Dept(50, "SECURITY", "JAMMU");
		// step 2: create emp object or find emp object with given dept object
		Emp e = new Emp(1500, "JILL", 2400.0, d );
		// step 3: save emp object into db using EmpDao
		e = dao.save(e);
		System.out.println("Employeed Saved: " + e);
		*/
		
		// delete emp "1500"
		dao.deleteById(1500);
		System.out.println("Employee Deleted.");
	}
}
