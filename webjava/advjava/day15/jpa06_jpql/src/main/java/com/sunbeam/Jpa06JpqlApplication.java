package com.sunbeam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.sunbeam.daos.MobileDao;
import com.sunbeam.daos.OrderDao;
import com.sunbeam.entities.Mobile;
import com.sunbeam.entities.Order;

@SpringBootApplication
public class Jpa06JpqlApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Jpa06JpqlApplication.class, args);
	}

	@Autowired
	private MobileDao mobileDao;
	@Autowired
	private OrderDao orderDao;
	
	@Transactional
	@Override
	public void run(String... args) throws Exception {
		/*
		List<Mobile> list = mobileDao.findByCompany("Apple");
		for (Mobile m : list)
			System.out.println(m);
		*/
		
		/*
		int count = mobileDao.deleteByCompany("Apple");
		System.out.println("Deleted Mobiles: " + count);
		*/
	
		/*
		int count = mobileDao.increasePriceByCompany(1000.0, "samsung");
		System.out.println("Modified Mobiles: " + count);
		*/
		
		/*
		List<Mobile> list = mobileDao.findByPriceRange(10000.0, 30000.0);
		for (Mobile m : list)
			System.out.println(m);
		*/
		
		/*
		List<String> companies = mobileDao.findDistinctCompanies();
		System.out.println(companies);
		*/
		
		/*
		List<Object[]> list = mobileDao.fetchAllMobiles();
		for (Object[] row : list)
			System.out.println(row[0] + ", " + row[1] + ", " + row[2]);
		*/

		/*
		List<Object[]> list = mobileDao.mobileCompanywiseTotalPrice();
		for (Object[] row : list)
			System.out.println(row[0] + ", " + row[1]);
		*/

		/*
		List<Object[]> list = orderDao.getOrdersInfo2();
		for (Object[] row : list)
			System.out.println(row[0] + ", " + row[1] + ", " + row[2]);
		*/

		/*
		List<Object[]> list = orderDao.getOrdersInfo2();
		for (Object[] row : list)
			System.out.println(row[0] + ", " + row[1] + ", " + row[2]);
		*/

		/*
		List<Object[]> list = orderDao.getOrdersInfo3();
		for (Object[] row : list)
			System.out.println(row[0] + ", " + row[1] + ", " + row[2]);
		*/
		
		/*
		List<Order> list = orderDao.findByUserId(1);
		for (Order o : list) {
			System.out.println(o + " -> " + o.getMobile().getName());
		}
		*/
		
		Mobile m = new Mobile(50, "iPhone 16", 8, 256, 90000, "Apple", "iphone.jpg");
		m = mobileDao.save(m);
		System.out.println("Mobile Saved: " + m);
	}
}
