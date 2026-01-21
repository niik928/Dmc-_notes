/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 23, 2024
 */

package com.sunbeam.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sunbeam.entities.Book;
import com.sunbeam.models.BookPrice;
import com.sunbeam.services.BookService;

@RequestMapping("/v2")
@RestController
public class BookRestControllerV2 {
	@Autowired
	private BookService bookService;
	
	// default status code = 200 (success)
	// status code = 500 (if server side error)
	@GetMapping("/books")
	public List<Book> getAllBooks() {
		List<Book> list = bookService.getAllBookList();
		return list;
	}

	@GetMapping("/books/{id}")
	public ResponseEntity<Book> getBookOfId(@PathVariable("id") int id) {
		try {
			Book bk = bookService.getBookById(id);
			return ResponseEntity.ok(bk); // OK => status code = 200
		}catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.noContent().build(); // noContent => status code = 204
		}
	}

	@PostMapping("/books")
	public ResponseEntity<String> saveBook(@RequestBody Book bk) {
		try {
			System.out.println("Adding Book: " + bk);
			int count = bookService.addBook(bk);
			String message = "Books Added: " + count;
			return ResponseEntity.created(null).body(message); // created() => status = 201
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.internalServerError().body("No Book Added.");
		}
	}
	
	@DeleteMapping("/books/{id}")
	public String deleteBook(@PathVariable("id") int id) {
		String message = "";
		try {
			int count = bookService.deleteBookById(id);
			message = "Books Deleted: " + count;
		} catch (Exception e) {
			e.printStackTrace();
			message = "Book Delete Failed.";
		}
		return message;
	}
	
	@PutMapping("/books/{id}")
	public String updateBook(@PathVariable("id") int id, @RequestBody Book bk) {
		String message;
		bk.setId(id);
		try {
			int count = bookService.updateBook(bk);
			message = "Books Updated: " + count;
		} catch (Exception e) {
			e.printStackTrace();
			message = "Book Update Failed.";
		}
		return message;
	}
	
	@PatchMapping("/books/{id}/updateprice")
	public String updateBookPrice(@PathVariable("id") int id, @RequestBody BookPrice bp) {
		String message;
		try {
			int count = bookService.updateBookPrice(id, bp.getPrice());
			message = "Books Price Updated: " + count;
		} catch (Exception e) {
			e.printStackTrace();
			message = "Book Price Update Failed.";
		}
		return message;
	}	
}
