/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 17, 2024
 */

package com.sunbeam.servlets;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ctl")
public class FrontController extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}
	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String page = req.getParameter("page");
		if(page == null)
			page = "index";
		ServletContext ctx = this.getServletContext();
		RequestDispatcher rd = null;
		if(page.equals("login"))
			rd = ctx.getRequestDispatcher("/login.jsp");
		else if(page.equals("subjects"))
			rd = ctx.getRequestDispatcher("/subjects2.jsp");
		else if(page.equals("books"))
			rd = ctx.getRequestDispatcher("/books.jsp");
		else if(page.equals("addcart"))
			rd = ctx.getRequestDispatcher("/addcart.jsp");
		else if(page.equals("showcart"))
			rd = ctx.getRequestDispatcher("/showcart.jsp");
		else if(page.equals("logout"))
			rd = ctx.getRequestDispatcher("/logout.jsp");
		else if(page.equals("index"))
			rd = ctx.getRequestDispatcher("/index.jsp");
		else 
			rd = ctx.getRequestDispatcher("/index.jsp");
		rd.forward(req, resp);
	}
}

