<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Demo 08</title>
</head>
<body>
	<h2>${initParam.pageLabel}</h2>
	
	<h4>Arithmetic Expression1: ${2 + 3 * 4}</h4>
	<h4>Arithmetic Expression2: ${22 div 7}</h4>
	
	<jsp:useBean id="curTime" class="java.util.Date" scope="page"/>
	<h4>Current Time: ${pageScope.curTime}</h4>
	<h4>Current Time: ${curTime}</h4>
	
	<h4>Current Date: ${curTime.date}-${curTime.month+1}-${curTime.year+1900}</h4>
	
	<h4>Date toString(): ${curTime.toString()}</h4>
</body>
</html>

