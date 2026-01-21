/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 14, 2024
 */

package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		
		// cookie will be deleted from client diskh
		Cookie c = new Cookie("uname", "");
		c.setMaxAge(-1);
		resp.addCookie(c);
		
		// destroy session
		HttpSession session = req.getSession();
		session.invalidate();
		
		PrintWriter out = resp.getWriter();
		ServletContext ctx = this.getServletContext();
		String color = ctx.getInitParameter("color");
		out.printf("<!DOCTYPE html>\r\n"
				+ "<html lang=\"en\">\r\n"
				+ "<head>\r\n"
				+ "    <meta charset=\"UTF-8\">\r\n"
				+ "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n"
				+ "    <title>Logout Page</title>\r\n"
				+ "</head>\r\n"
				+ "<body bgcolor='%s'>\r\n"
				+ "    <h2>Thank You!</h2>\r\n"
				+ "    <p>You have successfully logged out.</p>\r\n"
				+ "    <p><a href=\"index.html\">Login again</a></p>\r\n"
				+ "</body>\r\n"
				+ "</html>\r\n"
				+ "", color);
	}
}
