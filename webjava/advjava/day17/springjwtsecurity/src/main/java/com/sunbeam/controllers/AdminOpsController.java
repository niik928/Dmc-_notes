package com.sunbeam.controllers;

import java.security.Principal;
import java.util.Enumeration;

import javax.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminOpsController {
	@GetMapping("/admin/welcome")
	public String welcome(Principal user) {
		return "Hello Admin, " + user.getName();
	}
}
