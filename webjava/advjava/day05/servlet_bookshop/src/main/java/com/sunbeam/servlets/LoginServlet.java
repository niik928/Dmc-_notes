/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 14, 2024
 */

package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.sunbeam.daos.CustomerDao;
import com.sunbeam.entities.Customer;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// get email & password from req parameters (from index.html)
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		// validate credentials against database
		Customer dbCust = null;
		try (CustomerDao custDao = new CustomerDao()){
			dbCust = custDao.findByEmail(email);
			if(dbCust != null && password.equals(dbCust.getPassword())) {
				// login successful
				System.out.println("Login Successful...");
				// create a cookie to store user name and send to client
				Cookie c = new Cookie("uname", dbCust.getName());
				c.setMaxAge(3600); // make cookie persistent for 1 hour
				resp.addCookie(c);
				// store user object into session
				HttpSession session = req.getSession();
				session.setAttribute("user", dbCust);
				// create empty cart and add to session
				List<Integer> cart = new ArrayList<Integer>();
				session.setAttribute("cart", cart);
				// admin --> go to booklist servlet and customer --> go to subjects servlet
				if(dbCust.getName().equals("admin"))
					resp.sendRedirect("booklist");
				else
					resp.sendRedirect("subjects");
				//RequestDispatcher rd = req.getRequestDispatcher("subjects");
				//rd.forward(req, resp);
			}
			else {
				// login failed
				resp.setContentType("text/html");
				PrintWriter out = resp.getWriter();
				ServletContext ctx = this.getServletContext();
				String color = ctx.getInitParameter("color");
				out.printf("<!DOCTYPE html>\r\n"
						+ "<html lang=\"en\">\r\n"
						+ "<head>\r\n"
						+ "    <meta charset=\"UTF-8\">\r\n"
						+ "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n"
						+ "    <title>Login Failed</title>\r\n"
						+ "</head>\r\n"
						+ "<body bgcolor='%s'>\r\n"
						+ "    <h2>Sorry!</h2>\r\n"
						+ "    <p>Invalid email or password.</p>\r\n"
						+ "    <p><a href=\"index.html\">Login again</a>\r\n"
						+ "</body>\r\n"
						+ "</html>\r\n"
						+ "", color);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new ServletException(e);
		}
	}
}
