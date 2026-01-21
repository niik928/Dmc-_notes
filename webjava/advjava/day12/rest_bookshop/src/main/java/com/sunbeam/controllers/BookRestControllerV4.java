/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 23, 2024
 */

package com.sunbeam.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.sunbeam.entities.Book;
import com.sunbeam.models.BookPrice;
import com.sunbeam.models.Result;
import com.sunbeam.services.BookService;

@RequestMapping("/v4")
@RestController
public class BookRestControllerV4 {
	@Autowired
	private BookService bookService;
	
	@GetMapping("/books")
	public Result getAllBooks() {
		List<Book> list = bookService.getAllBookList();
		return Result.success(list);
	}

	@GetMapping("/books/{id}")
	public Result getBookOfId(@PathVariable("id") int id) {
		Book bk = bookService.getBookById(id);
		return Result.success(bk);
	}

	@PostMapping("/books")
	public Result saveBook(@RequestBody Book bk) {
		int count = bookService.addBook(bk);
		return Result.success("Books Added: " + count);
	}
	
	@DeleteMapping("/books/{id}")
	public Result deleteBook(@PathVariable("id") int id) {
		int count = bookService.deleteBookById(id);
		return Result.success("Books Deleted: " + count);
	}
	
	@PutMapping("/books/{id}")
	public Result updateBook(@PathVariable("id") int id, @RequestBody Book bk) {
		bk.setId(id);
		int count = bookService.updateBook(bk);
		return Result.success("Books Updated: " + count);
	}
	
	@PatchMapping("/books/{id}/updateprice")
	public Result updateBookPrice(@PathVariable("id") int id, @RequestBody BookPrice bp) {
		int count = bookService.updateBookPrice(id, bp.getPrice());
		return Result.success("Books Price Updated: " + count);
	}
	
	@ExceptionHandler(Exception.class)
	public Result handleException(Exception ex) {
		return Result.error(ex.getMessage());
	}
}



















