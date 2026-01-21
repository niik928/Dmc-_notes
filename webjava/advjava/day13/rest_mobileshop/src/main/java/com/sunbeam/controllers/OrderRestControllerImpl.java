/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 24, 2024
 */

package com.sunbeam.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.sunbeam.pojos.OrderDto;
import com.sunbeam.pojos.Result;
import com.sunbeam.services.OrderService;

@CrossOrigin
@RestController
public class OrderRestControllerImpl {
	@Autowired
	private OrderService orderService;
	@GetMapping("/orders/user/{id}")
	public Result getOrdersByUser(@PathVariable("id") int userId) {
		List<OrderDto> list = orderService.findOrderByUserId(userId);
		return Result.success(list);
	}
}
