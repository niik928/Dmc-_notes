<%@ page language="java" contentType="text/html" %>
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Error</title>
</head>
<body>
	<h3>Oops! Some error occurred.</h3>
	<h4>Please contact your vendor - nilesh@sunbeaminfo.com</h4>
	<h4 style="color: red">Error: <%= exception.getClass() + " -- " + exception.getMessage() %></h4>
</body>
</html>
