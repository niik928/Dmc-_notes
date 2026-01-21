/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 26, 2024
 */

package com.sunbeam.daos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sunbeam.entities.Order;

public interface OrderDao extends JpaRepository<Order, Integer> {
	// jpql -- implicit join syntax
	@Query("select o.id, o.user.name as uname, o.mobile.name as mname from Order o")
	List<Object[]> getOrdersInfo1();
	// jpql -- legacy join syntax
	@Query("select o.id, u.name, m.name from Order o, User u, Mobile m where u.id = o.user.id and m.id = o.mobile.id")
	List<Object[]> getOrdersInfo2();
	// jpql -- explicit join syntax
	@Query("select o.id, u.name, m.name from Order o join o.user u join o.mobile m")
	List<Object[]> getOrdersInfo3();	
	
	List<Order> findByUserId(int id);
}







