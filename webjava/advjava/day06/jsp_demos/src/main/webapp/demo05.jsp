<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Demo05</title>
</head>
<body>
	<jsp:forward page="demo05next.jsp">
		<jsp:param name="course" value="PG-DMC"/>
	</jsp:forward>
	
	<%--
	rd = request.getRequestDispatcher("demo05next.jsp");
	rd.forward(request, response);
	--%>
</body>
</html>