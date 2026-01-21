/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 28, 2024
 */

package com.sunbeam;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name = "orderdetails")
@Entity
public class OrderDetail {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int id;
	@Column(name = "prod_id")
	private int prodId; // FK
	private int quantity;
	private double rate;
	
	public OrderDetail() {
	}

	public OrderDetail(int id, int prodId, int quantity, double rate) {
		this.id = id;
		this.prodId = prodId;
		this.quantity = quantity;
		this.rate = rate;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getProdId() {
		return prodId;
	}

	public void setProdId(int prodId) {
		this.prodId = prodId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	@Override
	public String toString() {
		return "OrderDetail [id=" + id + ", prodId=" + prodId + ", quantity=" + quantity + ", rate=" + rate + "]";
	}
	
}
