package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.sunbeam.daos.BookDao;
import com.sunbeam.entities.Book;

@WebServlet("/booklist")
public class BookListServlet extends HttpServlet {
	protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws javax.servlet.ServletException ,java.io.IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Book List</title>");
		out.println("</head>");
		ServletContext ctx = this.getServletContext();
		String color = ctx.getInitParameter("color");
		out.printf("<body bgcolor='%s'>", color);
		out.println("<h2>List of All Books</h2>");
		out.println("<table border='1'>");
		out.println("<thead>");
		out.printf("<th>Id</th>");
		out.printf("<th>Name</th>");
		out.printf("<th>Author</th>");
		out.printf("<th>Subject</th>");
		out.printf("<th>Price</th>");
		out.printf("<th>Action</th>");
		out.println("</thead>");		
		try(BookDao bookDao = new BookDao()) {
			List<Book> list = bookDao.findAll();
			for (Book b : list) {
				out.println("<tr>");
				out.printf("<td>%d</td>", b.getId());
				out.printf("<td>%s</td>", b.getName());
				out.printf("<td>%s</td>", b.getAuthor());
				out.printf("<td>%s</td>", b.getSubject());
				out.printf("<td>%.2f</td>", b.getPrice());
				out.printf("<td><a href='editbook?id=%d'><img src='images/edit.png' alt='Edit' width='24' height='24'/></a> <a href='delbook?id=%d'><img src='images/delete.png' alt='Delete' width='24' height='24'/></a></td>",
								b.getId(), b.getId());
				out.println("</tr>");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		out.println("</table>");
		String message = (String) req.getAttribute("msg");
		if(message != null)
			out.println("<p>" + message + "</p>");
		out.println("<p><a href='logout'>Sign Out</a></p>\r\n");
		out.println("</body>");
		out.println("</html>");		
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
}
