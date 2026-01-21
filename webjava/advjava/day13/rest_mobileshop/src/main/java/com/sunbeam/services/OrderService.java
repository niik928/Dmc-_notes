/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 24, 2024
 */

package com.sunbeam.services;

import java.util.List;

import com.sunbeam.pojos.OrderDto;

public interface OrderService {
	List<OrderDto> findOrderByUserId(int userId);
}
