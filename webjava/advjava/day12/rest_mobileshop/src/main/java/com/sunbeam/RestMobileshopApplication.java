package com.sunbeam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sunbeam.daos.MobileDao;
import com.sunbeam.daos.OrderDao;
import com.sunbeam.daos.UserDao;
import com.sunbeam.mobilesapp.entities.Mobile;
import com.sunbeam.mobilesapp.entities.Order;
import com.sunbeam.pojos.User;

@SpringBootApplication
public class RestMobileshopApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(RestMobileshopApplication.class, args);
	}

	@Autowired
	private UserDao userDao;
	@Autowired
	private MobileDao mobileDao;
	@Autowired
	private OrderDao orderDao;
	
	@Override
	public void run(String... args) throws Exception {
		// testing code - UserDao methods
		/*
		User u = new User(0, "Nilesh", "nilesh", "nilesh@gmail.com", "9527331338");
		int count = userDao.save(u);
		System.out.println("Users Saved: " + count);
		*/
		/*
		User u = userDao.findById(1);
		u.setName("Nilesh Ghule");
		int count = userDao.update(u);
		System.out.println("Users Updated: " + count);
		*/
		
		/*
		User u = userDao.findByEmail("nilesh@gmail.com");
		if(u != null)
			System.out.println("User Found: " + u);
		else
			System.out.println("User Not Found.");
		*/
	
		/*
		List<User> list = userDao.findAll();
		list.forEach(System.out::println);
		*/
		
		/*
		Mobile m = new Mobile(0, "iPhone 16", 8, 128, "Apple", 90000, "iphone.jpeg");
		int count = mobileDao.save(m);
		System.out.println("Mobiles Saved: " + count);
		*/
		
		/*
		Mobile m = mobileDao.findById(6);
		System.out.println("Found: " + m);
		
		m.setPrice(89000);
		int count = mobileDao.update(m);
		System.out.println("Mobiles Updated: " + count);
		*/
		
		/*
		int count = mobileDao.deleteById(6);
		System.out.println("Mobiles Deleted: " + count);
		*/
		
		/*
		List<Mobile> list = mobileDao.findAll();
		list.forEach(System.out::println);
		*/
		
		/*
		Order o = new Order(0, 1, 2);
		int count = orderDao.save(o);
		System.out.println("Orders Saved: " + count);
		
		o = new Order(0, 1, 4);
		count = orderDao.save(o);
		System.out.println("Orders Saved: " + count);
		*/
		
		/*
		List<Order> list = orderDao.findByUserId(1);
		list.forEach(System.out::println);
		*/
		
		/*
		Order o = orderDao.findById(1);
		System.out.println("Found: " + o);
		
		o.setMobileId(5);
		int count = orderDao.update(o);
		System.out.println("Orders Updated: " + count);
		*/
		
		System.out.println("Started MobileShop application...");
	}
}
