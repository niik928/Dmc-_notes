package com.sunbeam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.PropertySource;

import com.bank.Account;
import com.bank.BankConfig;
import com.bank.ConsoleLoggerImpl;
import com.bank.FileLoggerImpl;
import com.bank.Logger;
import com.bank.TestSpEL;

@PropertySource("classpath:dmc.properties")
@Import(BankConfig.class)
@SpringBootApplication
public class Sb04StereoannApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Sb04StereoannApplication.class, args);
	}
	
	@Autowired
	private ApplicationContext ctx;
	
	@Value("${title}") // value of "title" will be fetched from application.properties
	private String title;	// and assigned to field "title".
	
	@Override
	public void run(String... args) throws Exception {
		ConsoleLoggerImpl consoleLogger = ctx.getBean(ConsoleLoggerImpl.class);
		FileLoggerImpl fileLogger = ctx.getBean(FileLoggerImpl.class);
		fileLogger.log("Hello, File Logger...");
		
		Account acc = ctx.getBean(Account.class);
		//acc.setLogger(consoleLogger);	// instead set using @Value()
		System.out.println("acc: " + acc);
		acc.deposit(4000);		
		System.out.println("acc: " + acc);
		acc.withdraw(3000);
		System.out.println("acc: " + acc);
		
		Logger consoleLoggerBean = (Logger) ctx.getBean("consoleLoggerImpl");
		consoleLoggerBean.log("Hello Spring Beans!!");
		
		Logger logger = ctx.getBean(Logger.class);
		consoleLoggerBean.log("Bye Spring Beans!!");

		System.out.println("Title: " + title);
		
		TestSpEL obj = ctx.getBean(TestSpEL.class);
		obj.printInfo();
	}
}


