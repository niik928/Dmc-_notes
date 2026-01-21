<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Demo06 Result</title>
</head>
<body>
	<jsp:useBean id="cb" class="com.sunbeam.CapNameBean"/>
	<jsp:setProperty name="cb" property="uname" param="user" />
	<% cb.convert(); %>
	Result: <jsp:getProperty name="cb" property="capName" />
</body>
</html>