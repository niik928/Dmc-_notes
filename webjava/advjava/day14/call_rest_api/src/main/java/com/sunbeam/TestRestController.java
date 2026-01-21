/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 25, 2024
 */

package com.sunbeam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
public class TestRestController {
	@Autowired
	private RestTemplate restTemplate;
	
	@GetMapping("/hello")
	public String sayHello() {
		return "Hello, DMC!";
	}
	
	@Autowired
	private ObjectMapper objectMapper;
	
	@GetMapping("/rest1")
	public FlowerSupport callRestApi1() throws Exception {
		// get json string from rest api
		String url = "https://reqres.in/api/unknown/2";
		String resp = restTemplate.getForObject(url, String.class);
		// convert json to java class object
		FlowerSupport fs = objectMapper.readValue(resp, FlowerSupport.class);
		System.out.println("fs");
		return fs;
	}
	
	@GetMapping("/rest2")
	public FlowerSupport callRestApi2() throws Exception {
		// get json string from rest api and convert into java object
		String url = "https://reqres.in/api/unknown/2";
		FlowerSupport fs = restTemplate.getForObject(url, FlowerSupport.class);
		return fs;
	}	
}
