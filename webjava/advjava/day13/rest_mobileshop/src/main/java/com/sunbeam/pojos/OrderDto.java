/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 24, 2024
 */

package com.sunbeam.pojos;

import com.sunbeam.mobilesapp.entities.Mobile;

public class OrderDto {
	private int id;
	private User user;
	private Mobile mobile;
	public OrderDto() {
	}
	public OrderDto(int id, User user, Mobile mobile) {
		this.id = id;
		this.user = user;
		this.mobile = mobile;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Mobile getMobile() {
		return mobile;
	}
	public void setMobile(Mobile mobile) {
		this.mobile = mobile;
	}
	@Override
	public String toString() {
		return "OrderDto [id=" + id + ", user=" + user + ", mobile=" + mobile + "]";
	}
}
