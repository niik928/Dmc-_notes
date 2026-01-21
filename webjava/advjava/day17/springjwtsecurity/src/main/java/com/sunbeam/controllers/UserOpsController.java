package com.sunbeam.controllers;

import java.security.Principal;
import java.util.Enumeration;

import javax.servlet.http.HttpSession;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserOpsController {
	@GetMapping("/user/welcome")
	public String welcome(Principal user) {
		return "Hello User, " + user.getName();
	}
	
	@GetMapping("/user/test")
	public String test() {
		return "Hello Test";
	}
}
