/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 25, 2024
 */

package com.sunbeam;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeDao extends JpaRepository<Employee, Integer> {
	List<Employee> findByJob(String job);
	List<Employee> findByNameStartsWith(String prefix);
	List<Employee> findByNameContaining(String str);
	List<Employee> findByCommLessThan(double val);
	List<Employee> findBySalBetween(double min, double max);
	List<Employee> findByDeptnoAndSalBetween(int i, double d, double e);
	List<Employee> findByJobOrderBySalDesc(String job);
}
