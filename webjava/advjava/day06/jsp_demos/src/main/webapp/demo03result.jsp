<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Result</title>
</head>
<body>
	<h3>Result</h3>
	<%
		String name = request.getParameter("username");
		name = name.toUpperCase();
	%>
	<h4>Your Name: <%= name %></h4>
</body>
</html>