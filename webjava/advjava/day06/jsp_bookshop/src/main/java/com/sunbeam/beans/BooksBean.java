/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 16, 2024
 */

package com.sunbeam.beans;

import java.util.ArrayList;
import java.util.List;

import com.sunbeam.daos.BookDao;
import com.sunbeam.entities.Book;

public class BooksBean {
	private String subject;
	private List<Book> books;
	public BooksBean() {
		this.books = new ArrayList<Book>();
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public List<Book> getBooks() {
		return books;
	}
	public void setBooks(List<Book> books) {
		this.books = books;
	}
	public void fetchBooks() {
		try(BookDao bookDao = new BookDao()) {
			this.books = bookDao.findBySubject(this.subject);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
