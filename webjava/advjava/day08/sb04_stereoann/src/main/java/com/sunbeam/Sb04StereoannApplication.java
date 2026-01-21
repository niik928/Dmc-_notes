package com.sunbeam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;

import com.bank.Account;
import com.bank.BankConfig;
import com.bank.ConsoleLoggerImpl;
import com.bank.FileLoggerImpl;
import com.bank.Logger;

@Import(BankConfig.class)
@SpringBootApplication
public class Sb04StereoannApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Sb04StereoannApplication.class, args);
	}
	
	@Autowired
	private ApplicationContext ctx;
	
	@Override
	public void run(String... args) throws Exception {
		ConsoleLoggerImpl consoleLogger = ctx.getBean(ConsoleLoggerImpl.class);
		FileLoggerImpl fileLogger = ctx.getBean(FileLoggerImpl.class);
		Account acc = ctx.getBean(Account.class);
		acc.setLogger(consoleLogger);
		System.out.println("acc: " + acc);
		acc.deposit(4000);		
		System.out.println("acc: " + acc);
		acc.withdraw(3000);
		System.out.println("acc: " + acc);
		
		Logger logger = ctx.getBean(Logger.class);
		logger.log("Hello Logger ...");
	}
}
