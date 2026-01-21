/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 26, 2024
 */

package com.sunbeam.daos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sunbeam.entities.Mobile;

public interface MobileDao extends JpaRepository<Mobile, Integer> {
	List<Mobile> findByCompany(String company);
	@Modifying
	@Query("delete from Mobile m WHERE m.company=?1")
	int deleteByCompany(String company);
	
	//@Modifying
	//@Query("update Mobile m set m.price = m.price + ?1 where m.company = ?2")
	//int increasePriceByCompany(double priceIncr, String company);
	
	@Modifying
	@Query("update Mobile m set m.price = m.price + :inc where m.company = :comp")
	int increasePriceByCompany(@Param("inc") double priceIncr, @Param("comp") String company);
	
	@Query("select m from Mobile m where m.price between :mn and :mx order by m.price desc")
	List<Mobile> findByPriceRange(@Param("mn") double min, @Param("mx") double max);
	
	@Query("select distinct m.company from Mobile m")
	List<String> findDistinctCompanies();
	
	// calling param constructor to collect desired columns and give default values to remaining fields
	//@Query("select new Mobile(0, m.name, 0, 0, m.price, m.company, null) from Mobile m") // query syntax supported in hibernate, not in JPA
	//List<Mobile> fetchAllMobiles();
	
	@Query("select m.name, m.company, m.price from Mobile m")
	List<Object[]> fetchAllMobiles();
	
	@Query("select m.company, sum(m.price) as total from Mobile m group by m.company")
	List<Object[]> mobileCompanywiseTotalPrice();
}
