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

@WebServlet("/books")
public class BooksServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String subject = req.getParameter("subject"); // from prev page subject radio button
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		ServletContext ctx = this.getServletContext();
		String color = ctx.getInitParameter("color");
		out.printf("<!DOCTYPE html>\r\n"
				+ "<html lang=\"en\">\r\n"
				+ "<head>\r\n"
				+ "    <meta charset=\"UTF-8\">\r\n"
				+ "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n"
				+ "    <title>Books Page</title>\r\n"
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

		out.println("<h2>Subject Books</h2>");
		out.println("<form method='post' action='addcart'>");
		try(BookDao bookDao = new BookDao()) {
			List<Book> list = bookDao.findBySubject(subject);
			for (Book b : list) {
				out.printf("<input type='checkbox' name='book' value='%d'/> %s - %s", b.getId(), b.getName(), b.getAuthor());
				out.println("<br/>");
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServletException(e);
		}
		out.println("<input type='submit' value='Add Cart'/>");
		out.println("</form>");
		out.println("</body>\r\n"
				+ "</html>");
	}
}
