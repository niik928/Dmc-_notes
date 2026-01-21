/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 19, 2024
 */

package com.sunbeam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class NotificationServiceClient {
	@Autowired(required=false) //field level - autowiring
	//@Qualifier("mockSmsService")
	private NotificationService service;
	
	public NotificationServiceClient() {
	}

	//@Autowired //constructor level - autowiring
	public NotificationServiceClient(NotificationService service) {
		this.service = service;
	}

	public NotificationService getService() {
		return service;
	}
	//@Autowired // setter level - autowiring
	public void setService(NotificationService service) {
		this.service = service;
	}

	public void notifyUser(String to, String message) {
		//System.out.println("Sending " + to + " => " + message);
		if(service == null)
			System.out.println("NotificationService is not available.");
		else
			service.sendNotification(to, message);
	}
}
