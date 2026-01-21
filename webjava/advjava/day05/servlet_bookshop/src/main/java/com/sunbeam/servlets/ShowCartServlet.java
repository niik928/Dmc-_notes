/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 14, 2024
 */

package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.sunbeam.daos.BookDao;
import com.sunbeam.entities.Book;
import com.sunbeam.entities.Customer;

@WebServlet("/showcart")
public class ShowCartServlet extends HttpServlet {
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
		PrintWriter out = resp.getWriter();
		ServletContext ctx = this.getServletContext();
		String color = ctx.getInitParameter("color");
		out.printf("<!DOCTYPE html>\r\n"
				+ "<html lang=\"en\">\r\n"
				+ "<head>\r\n"
				+ "    <meta charset=\"UTF-8\">\r\n"
				+ "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n"
				+ "    <title>Cart Page</title>\r\n"
				+ "</head>\r\n"
				+ "<body bgcolor='%s'>", color);
		
		// retrieve "uname" cookie and display Hello, username message
		String userName = "";
		Cookie[] arr = req.getCookies();
		if(arr != null) {
			for(Cookie c : arr) {
				if(c.getName().equals("uname")) {
					userName = c.getValue();
					break;
				}
			}
		}
		// retrive user from session and display its email
		HttpSession session = req.getSession();
		Customer user = (Customer) session.getAttribute("user");
		out.printf("Hello, %s - %s <hr/>\n", userName, user.getEmail());

		out.println("<h2>Shopping Cart</h2>");
		
		// retrieve cart from session and display its contents
		out.println("<table border='1'>");
		out.println("<thead>");
		out.printf("<th>Id</th>");
		out.printf("<th>Name</th>");
		out.printf("<th>Author</th>");
		out.printf("<th>Subject</th>");
		out.printf("<th>Price</th>");
		out.println("</thead>");	
		List<Integer> cart = (List<Integer>) session.getAttribute("cart");
		try(BookDao bookDao = new BookDao()) {
			for (Integer id : cart) {
				Book b = bookDao.findById(id);
				out.println("<tr>");
				out.printf("<td>%d</td>", id);
				out.printf("<td>%s</td>", b.getName());
				out.printf("<td>%s</td>", b.getAuthor());
				out.printf("<td>%s</td>", b.getSubject());
				out.printf("<td>%f</td>", b.getPrice());
				out.println("</tr>");			
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new ServletException(e);
		}
		out.println("</table>");
		out.println("<p><a href='logout'>Sign Out</a></p>\r\n");
		out.println("</body>\r\n"
				+ "</html>");
	}
}


