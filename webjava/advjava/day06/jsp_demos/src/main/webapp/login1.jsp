<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login</title>
</head>
<body>
	<jsp:useBean id="lb" class="com.sunbeam.LoginBean"/>
	<jsp:setProperty name="lb" property="*" />
	<% lb.authenticate(); %>
	<% if(lb.getCust() != null) { %>
		<h4>Welcome, <%= lb.getCust().getName() %></h4>
		Mobile: <%= lb.getCust().getMobile() %> <br/>
		Address: <%= lb.getCust().getAddress() %> <br/> 
	<% } else { %>
		<h4>Invalid email or password.</h4>
	<% } %>
</body>
</html>
