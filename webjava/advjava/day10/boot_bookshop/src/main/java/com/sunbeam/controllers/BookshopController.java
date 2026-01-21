/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 21, 2024
 */

package com.sunbeam.controllers;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sunbeam.services.BookService;

@Controller
public class BookshopController {
	@Autowired
	private BookService bookService;
	@RequestMapping("/subjects")
	public String showSubjects(HttpServletRequest request) {
		List<String> list = bookService.getAllSubjects();
		request.setAttribute("subjectList", list);
		return "subjects"; // prefix="/", suffix=".jsp" ==> /subjects.jsp 
	}
}
