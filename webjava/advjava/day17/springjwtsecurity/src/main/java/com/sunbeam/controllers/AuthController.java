package com.sunbeam.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sunbeam.daos.AppUserDao;
import com.sunbeam.dtos.Credentials;
import com.sunbeam.entities.AppUser;
import com.sunbeam.security.JwtUtil;

@RestController
public class AuthController {
	// request body: { "email": "...", "passwd": "xxx" }
	// response body: jwt token
	@Autowired
	private AuthenticationManager authManager;
	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/signin")
	public ResponseEntity<?> authenticate(@RequestBody Credentials cred) {
		try {
			// authenticate user with authentication manager
			Authentication auth = new UsernamePasswordAuthenticationToken(cred.getEmail(), cred.getPasswd());
			System.out.println("BEFORE AUTH: " + auth);
			auth = authManager.authenticate(auth);
			System.out.println("AFTER AUTH: " + auth);
			// after authentication, create JWT token and return.
			String token = jwtUtil.createToken(auth);
			return ResponseEntity.ok(token);
		} 
		catch (BadCredentialsException e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
		}
		catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.internalServerError().body(e.getMessage());
		}	
	}
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private AppUserDao userDao;
	
	@PostMapping("/signup")
	public AppUser registerUser(@RequestBody Credentials cred) {
		String encPassword = passwordEncoder.encode(cred.getPasswd());
		AppUser user = new AppUser(0, cred.getEmail(), encPassword, 1, null, "ROLE_USER");
		userDao.save(user);
		return user;
	}
}
