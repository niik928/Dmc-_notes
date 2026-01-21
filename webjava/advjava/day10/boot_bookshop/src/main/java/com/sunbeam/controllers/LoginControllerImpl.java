/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 21, 2024
 */

package com.sunbeam.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sunbeam.entities.Customer;
import com.sunbeam.models.Credentials;
import com.sunbeam.services.CustomerService;

@Controller
public class LoginControllerImpl {
	@Autowired
	private CustomerService custService;
	
	@RequestMapping("/login")
	public String authenticate(Credentials cr) {
		Customer cust = custService.authenticate(cr);
		if(cust == null)
			return "failed";
		return "redirect:subjects";
	}
}







