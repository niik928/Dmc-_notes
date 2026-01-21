/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 24, 2024
 */

package com.sunbeam.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sunbeam.daos.MobileDao;
import com.sunbeam.daos.OrderDao;
import com.sunbeam.daos.UserDao;
import com.sunbeam.mobilesapp.entities.Mobile;
import com.sunbeam.mobilesapp.entities.Order;
import com.sunbeam.pojos.OrderDto;
import com.sunbeam.pojos.User;

@Service
public class OrderServiceImpl implements OrderService {
	@Autowired
	private OrderDao orderDao;
	@Autowired
	private MobileDao mobileDao;
	@Autowired
	private UserDao userDao;
	@Override
	public List<OrderDto> findOrderByUserId(int userId) {
		List<OrderDto> list = new ArrayList<OrderDto>();
		List<Order> orderList = orderDao.findByUserId(userId);
		for (Order order : orderList) {
			int orderId = order.getId();
			Mobile mobile = mobileDao.findById(order.getMobileId());
			User user = userDao.findById(order.getUserId());
			OrderDto dto = new OrderDto(orderId, user, mobile);
			list.add(dto);
		}
		return list;
	}

}
