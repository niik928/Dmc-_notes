/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 18, 2024
 */

package com.bank;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component // default bean id = consoleLoggerImpl
public class ConsoleLoggerImpl implements Logger {
	@Override
	public void log(String message) {
		System.out.println("Console: " + message);
	}
}
