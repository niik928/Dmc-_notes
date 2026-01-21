package com.sunbeam;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

@SpringBootApplication
public class Sb03LifecycleApplication implements CommandLineRunner, ApplicationContextAware {
	public static void main(String[] args) {
		SpringApplication.run(Sb03LifecycleApplication.class, args);
	}

	private ApplicationContext ctx;
	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.ctx = applicationContext;
	}
	
	@Override
	public void run(String... args) throws Exception {
		Box b1 = (Box) ctx.getBean("b1");
		System.out.println(b1.calcVolume());
		Box b2 = (Box) ctx.getBean("b2");
		System.out.println(b2.calcVolume());
	}
}
