/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 28, 2024
 */

package com.sunbeam;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringHibernateMain {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("beans.xml");
		ctx.registerShutdownHook(); // auto calls ctx.close() when appln exits.
		
		ProductDaoImpl dao = ctx.getBean(ProductDaoImpl.class);
		Product p = dao.findById(1);
		System.out.println("Found: " + p);
		//ctx.close();
	}
}
