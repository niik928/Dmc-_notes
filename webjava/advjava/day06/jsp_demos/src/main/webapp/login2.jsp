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
	<jsp:useBean id="lb" class="com.sunbeam.LoginBean"/>
	<jsp:setProperty name="lb" property="*" />
	${ lb.authenticate() }
	<c:choose>
		<c:when test="${not empty lb.cust}">
			<h4>Welcome, ${ lb.cust.name } </h4>
			Mobile: ${ lb.cust.mobile } <br/>
			Address: ${ lb.cust.address } <br/> 
		</c:when>
		<c:otherwise>
			<h4>Invalid email or password.</h4>
		</c:otherwise>
	</c:choose>
</body>
</html>
