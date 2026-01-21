/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 19, 2024
 */

package com.sunbeam;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
public class SmtpEmailService implements NotificationService {
	@Autowired
	private JavaMailSender javaMailSender;
	
	@Override
	public void sendNotification(String to, String msg) {
		try {
			MimeMessage message = javaMailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true);
			helper.setSubject("DMC Spring Boot Email");
			helper.setTo(to);
			helper.setText(msg, true);
			javaMailSender.send(message);
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}
}
