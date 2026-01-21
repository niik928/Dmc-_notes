/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 13, 2024
 */

package com.sunbeam;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(
		value = "/demo05",
		initParams = {
			@WebInitParam(name = "color", value = "cyan"),
			@WebInitParam(name = "greet", value = "Good Night"),
			@WebInitParam(name = "course", value = "DAC")
		}
	)
public class Demo05Servlet extends HttpServlet {
	private String color = "";
	private String greeting = "";
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		this.color = config.getInitParameter("color");
		this.greeting = config.getInitParameter("greet");
	}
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
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Colored Page</title>");
		out.println("</head>");
		out.printf("<body bgcolor='%s'>", this.color);
		out.printf("<h2>My color is <u>%s</u></h2>", this.color);
		String course = this.getInitParameter("course");
		out.printf("<h3>%s, %s!!</h3>", this.greeting, course);
		out.println("</body>");
		out.println("</html>");
	}
}




