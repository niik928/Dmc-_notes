/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 17, 2024
 */

package com.sunbeam.beans;

import java.util.ArrayList;
import java.util.List;

import com.sunbeam.daos.BookDao;
import com.sunbeam.entities.Book;

public class CartBean {
	private String[] bookIds;
	private List<Book> bookList;
	public CartBean() {
		bookList = new ArrayList<>();
	}
	public String[] getBookIds() {
		return bookIds;
	}
	public void setBookIds(String[] bookIds) {
		this.bookIds = bookIds;
	}
	public List<Book> getBookList() {
		return bookList;
	}
	public void setBookList(List<Book> bookList) {
		this.bookList = bookList;
	}
	public void addToCart() {
		try(BookDao bookDao = new BookDao()) {
			for (String bookId : bookIds) {
				int id = Integer.parseInt(bookId);
				Book b = bookDao.findById(id);
				this.bookList.add(b);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}





