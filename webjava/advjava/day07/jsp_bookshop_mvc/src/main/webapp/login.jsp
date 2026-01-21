<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login</title>
</head>
<body>
	<jsp:useBean id="lb" class="com.sunbeam.beans.LoginBean" scope="session"/>
	<jsp:setProperty name="lb" property="*" />
	${lb.authenticate()}
	<c:choose>
		<c:when test="${not empty lb.cust}">
			<c:redirect url="ctl?page=subjects"/>
		</c:when>
		<c:otherwise>
			Hello, ${lb.email} <br/>
			Invalid email or password.
			<p>
				<a href="ctl?page=index">Login Again</a>
			</p>
		</c:otherwise>
	</c:choose>
</body>
</html>

