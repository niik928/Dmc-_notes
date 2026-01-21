<%@page import="java.util.Date"%>
<%@ page language="java" contentType="text/html" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Demo01</title>
</head>
<body>
	<h2>Hello, DMC!!</h2>
	<%-- Simple JSP comment --%>
	<%!
		private int count = 0;
	
		public void jspInit() {
			System.out.println("demo01 - jspInit() called...");
		}
		public void jspDestroy() {
			System.out.println("demo01 - jspDestroy() called...");
		}
	%>	
	<% count++; %>
	<% 
		if(count % 2 == 0)
			out.println("Even Count: " + count);
		else
			out.println("Odd Count: " + count);
	%>
	<br/><br/>
	Current Time: <%= new Date() %>
</body>
</html>






