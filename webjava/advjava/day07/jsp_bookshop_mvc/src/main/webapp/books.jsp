<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Subject Books</title>
</head>
<body>
	Hello, ${lb.email} <br/>
	<h2>Subject Books</h2>
	<jsp:useBean id="bb" class="com.sunbeam.beans.BooksBean"/>
	<jsp:setProperty name="bb" property="*" />
	${bb.fetchBooks()}
	<form method="post" action="ctl?page=addcart">
		<c:forEach var="b" items="${bb.books}">
			<input type="checkbox" name="book" value="${b.id}"/> ${b.name} - ${b.author} <br/>
		</c:forEach>
		<input type="submit" value="Add Cart"/>
	</form>
</body>
</html>


