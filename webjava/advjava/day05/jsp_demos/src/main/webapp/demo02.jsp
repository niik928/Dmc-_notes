<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Demo02</title>
</head>
<body>
	<table border="1" width="100%">
		<tr>
			<td>
				<%--
				<%@include file="header.jsp"%>
				--%>
				<jsp:include page="header.jsp"/>
			</td>
		</tr>
		<tr>
			<td height="400px">
				Simple header & footer demo
			</td>
		</tr>
		<tr>
			<td>
				<jsp:include page="footer.jsp"/>
				<%--
				<%@include file="footer.jsp"%>
				--%>	
			</td>
		</tr>
	</table>
</body>
</html>
