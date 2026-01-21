/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 21, 2024
 */

package com.sunbeam.daos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.sunbeam.entities.Book;

public interface BookDao extends JpaRepository<Book, Integer> {
	List<Book> findAll();
	List<Book> findBySubject(String subject);
	Book findById(int id);
	Book save(Book b);
	//int update(Book b);
	int deleteById(int id);
	@Query(value="SELECT DISTINCT subject FROM books", nativeQuery=true)
	List<String> findAllSubjects();
}
