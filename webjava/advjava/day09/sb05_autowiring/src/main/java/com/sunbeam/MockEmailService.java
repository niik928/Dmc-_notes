/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 19, 2024
 */

package com.sunbeam;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component//("service")
public class MockEmailService implements NotificationService {
	@Override
	public void sendNotification(String to, String msg) {
		System.out.println("Sending EMAIL " + to + " => " + msg);	
	}
}
