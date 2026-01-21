/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 28, 2024
 */

package com.sunbeam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class HibernateCrudMain {
	/*
	public static void main(String[] args) {
		SessionFactory factory = HbUtil.getSessionFactory();
		
		Session session1 = factory.openSession();
		Session session2 = factory.openSession();
		
		System.out.println("session1 == session2 :: " + (session1 == session2));

		Product p1 = session1.find(Product.class, 1);
		System.out.println("p1 Found: " + p1);
		
		Product p2 = session2.find(Product.class, 1);
		System.out.println("p2 Found: " + p2);
		
		session2.close();
		session1.close();
		factory.close();
	}
	*/

	/*
	public static void main(String[] args) {
		SessionFactory factory = HbUtil.getSessionFactory();
		
		Session session1 = factory.getCurrentSession();
		Session session2 = factory.getCurrentSession();
		
		System.out.println("session1 == session2 :: " + (session1 == session2));
		
		Transaction tx = session1.beginTransaction();
		try {
			Product p1 = session1.find(Product.class, 1);
			System.out.println("p1 Found: " + p1);	
			
			Product p2 = session2.find(Product.class, 1);
			System.out.println("p2 Found: " + p2);
			tx.commit();
		}
		catch (Exception e) {
			e.printStackTrace();
			tx.rollback();
		}
		session2.close();
		session1.close();
		factory.close();
	}
	*/
	
	/*
	public static void main(String[] args) {
		SessionFactory factory = HbUtil.getSessionFactory();
		
		Session session = factory.getCurrentSession();
		
		Product p = null;
		Transaction tx = session.beginTransaction();
		try {
			p = session.find(Product.class, 1);
			System.out.println("Found: " + p);	
			
			tx.commit();
		}
		catch (Exception e) {
			e.printStackTrace();
			tx.rollback();
		}

		// code below will fail with org.hibernate.LazyInitializationException
		// to make it working properly, put it in above try block before tx.commit().
		System.out.println("Product added in Below Orders: ");
		for(OrderDetail od : p.getDetails())
			System.out.println(od);

		session.close();
		factory.close();
	}
	*/

	/*
	public static void main(String[] args) {
		SessionFactory factory = HbUtil.getSessionFactory();
		
		Session session = factory.getCurrentSession();
		
		Transaction tx = session.beginTransaction();
		try {
			Product p1 = session.find(Product.class, 1);
			System.out.println("p1 Found: " + p1);	
			
			Product p2 = session.find(Product.class, 1);
			System.out.println("p2 Found: " + p2);	
			
			session.refresh(p1);
			System.out.println("p1 Refreshed: " + p1);
			tx.commit();
		}
		catch (Exception e) {
			e.printStackTrace();
			tx.rollback();
		}

		session.close();
		factory.close();
	}
	*/
	

	public static void main(String[] args) {
		SessionFactory factory = HbUtil.getSessionFactory();
		
		Session session = factory.getCurrentSession();
		
		Transaction tx = session.beginTransaction();
		try {
			Product p1 = session.get(Product.class, 1);
			System.out.println("p1 Found: " + p1);	
			System.out.println("p1 class: " + p1.getClass().getName());

			Product p2 = session.load(Product.class, 2);
			System.out.println("p2 class: " + p2.getClass().getName());
			System.out.println("p2 Found: " + p2);	
			
			tx.commit();
		}
		catch (Exception e) {
			e.printStackTrace();
			tx.rollback();
		}

		session.close();
		factory.close();
	}

}
