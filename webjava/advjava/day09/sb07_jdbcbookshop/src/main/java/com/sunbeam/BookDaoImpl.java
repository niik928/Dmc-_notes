/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 19, 2024
 */

package com.sunbeam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BookDaoImpl implements BookDao {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	@Autowired
	private BookRowMapper bookRowMapper;
	
	@Override
	public int save(Book b) {
		String sql = "INSERT INTO books(name,author,subject,price) VALUES(?,?,?,?)";
		int count = jdbcTemplate.update(sql, b.getName(), b.getAuthor(), b.getSubject(), b.getPrice());
		return count;
	}
	
	@Override
	public List<Book> findBySubject(String subject) {
		String sql = "SELECT * FROM books WHERE subject=?";
		List<Book> list = jdbcTemplate.query(sql, bookRowMapper, subject);
		return list;
	}
}








