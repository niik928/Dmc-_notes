<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add Cart</title>
</head>
<body>
	<jsp:useBean id="cb" class="com.sunbeam.beans.CartBean" scope="session"/>
	<jsp:setProperty name="cb" property="bookIds" param="book"/>
	${cb.addToCart()}
	<jsp:forward page="ctl?page=subjects">
		<jsp:param name="cart_count" value="${cb.bookList.size()}"/>
	</jsp:forward>
</body>
</html>