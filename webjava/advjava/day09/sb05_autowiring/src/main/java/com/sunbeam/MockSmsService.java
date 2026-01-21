/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 19, 2024
 */

package com.sunbeam;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
public class MockSmsService implements NotificationService {
	@Override
	public void sendNotification(String to, String msg) {
		System.out.println("Sending SMS " + to + " => " + msg);	
	}
}
