/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 18, 2024
 */

package com.bank;

import java.io.FileOutputStream;
import java.io.PrintStream;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component // default bean name = fileLoggerImpl
public class FileLoggerImpl implements Logger {
	@Value("${log.file.path}")
	private String logFilePath;
	
	public FileLoggerImpl() {
		this.logFilePath = "applog.txt";
	}
	
	public String getLogFilePath() {
		return logFilePath;
	}

	public void setLogFilePath(String logFilePath) {
		this.logFilePath = logFilePath;
	}

	@Override
	public void log(String message) {
		System.out.println("File: " + message);
		try(FileOutputStream fout = new FileOutputStream(this.logFilePath, true)) {
			try(PrintStream out = new PrintStream(fout)) {
				out.println(message);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}













