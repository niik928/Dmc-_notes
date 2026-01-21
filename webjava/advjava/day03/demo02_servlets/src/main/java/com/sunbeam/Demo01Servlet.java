/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 13, 2024
 */

package com.sunbeam;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet("/demo01")
public class Demo01Servlet extends HttpServlet {
	// doGet() is not implemented,
	// when request received from client, it will call HttpServlet.service() which in turn will call
	// HttpServlet.doGet() and it will throw the exception "GET is not supported"
}

