/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 18, 2024
 */

package com.sunbeam;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

public class BoxImpl implements Box, 
		InitializingBean, DisposableBean, BeanNameAware, ApplicationContextAware {
	private int length;
	private int breadth;
	private int height;
	
	public BoxImpl() {
		System.out.println("BoxImpl.BoxImpl() called.");
	}

	public BoxImpl(int length, int breadth, int height) {
		this.length = length;
		this.breadth = breadth;
		this.height = height;
		System.out.println("BoxImpl.BoxImpl(int,int,int) called.");	
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
		System.out.println("BoxImpl.setLength() called.");	
	}

	public int getBreadth() {
		return breadth;
	}

	public void setBreadth(int breadth) {
		this.breadth = breadth;
		System.out.println("BoxImpl.setBreadth() called.");
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
		System.out.println("BoxImpl.setHeight() called.");
	}

	@Override
	public String toString() {
		return "BoxImpl [length=" + length + ", breadth=" + breadth + ", height=" + height + "]";
	}
	
	public int calcVolume() {
		System.out.println("BoxImpl.calcVolume() called.");
		return this.length * this.breadth * this.height;
	}
	
	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println(this.beanName + ": BoxImpl: InitializingBean.afterPropertiesSet() called.");
	}
	
	@PostConstruct
	public void boxInit() {
		System.out.println(this.beanName + ": BoxImpl.boxInit() - @PostConstruct method called.");
	}
	
	private String beanName;
	@Override
	public void setBeanName(String name) {
		this.beanName = name;
		System.out.println(this.beanName + ": BoxImpl - BeanNameAware.setBeanName() method called.");
	}
	
	private ApplicationContext ctx;
	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.ctx = applicationContext;
		System.out.println(this.beanName + ": BoxImpl - ApplicationContextAware.setApplicationContext() method called.");
	}
	
	@Override
	public void destroy() throws Exception {
		System.out.println(this.beanName + ": BoxImpl: DisposableBean.destroy() called.");		
	}

	@PreDestroy
	public void boxDestroy() {
		System.out.println(this.beanName + ": BoxImpl.boxDestroy() - @PreDestroy method called.");
	}
}
