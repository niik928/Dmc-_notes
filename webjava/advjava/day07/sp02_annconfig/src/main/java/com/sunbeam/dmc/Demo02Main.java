/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 17, 2024
 */

package com.sunbeam.dmc;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Demo02Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

		// code below will work if there is single bean definition of BoxImpl type; otherwise NoUniqueBeanDefinitionException
		//BoxImpl b = ctx.getBean(BoxImpl.class);
		//System.out.println("b Volume: " + b.calcVolume());
		
		BoxImpl b1 = (BoxImpl) ctx.getBean("b1");
		System.out.println("b1 Volume: " + b1.calcVolume());
	
		BoxImpl b2 = (BoxImpl) ctx.getBean("b2");
		System.out.println("b2 Volume: " + b2.calcVolume());

		ctx.close();
	}
}
