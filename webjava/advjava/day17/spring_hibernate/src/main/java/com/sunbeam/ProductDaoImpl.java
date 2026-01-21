/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 28, 2024
 */

package com.sunbeam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class ProductDaoImpl {
	@Autowired
	private SessionFactory factory;

	@Transactional
	public Product findById(int prodId) {
		Session session = factory.getCurrentSession();
		Product p = session.find(Product.class, prodId);
		return p;
	}
}



