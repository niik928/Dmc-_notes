<%@page import="java.util.Date"%>
<%@page import="java.util.Random"%>
<%@ page language="java" contentType="text/html"%>
<%@page errorPage="showerror.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Demo04</title>
</head>
<body>
	<h3>This page generates error randomly. Just Refresh...</h3>
	<%
		String name = null;
		Random r = new Random();
		if(r.nextInt() % 5 != 0)
			name = "Sunbeam";	
	%>
	<h3>Name: <%= name.toUpperCase() %></h3>
	Time: <%= new Date() %>
</body>
</html>



