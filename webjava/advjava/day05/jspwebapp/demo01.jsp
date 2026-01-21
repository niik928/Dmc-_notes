<%@page language="java" import="java.util.Date" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Demo01</title>
</head>
<body>
    <%-- Simple JSP comment --%>
    <%! // fields
        int count = 0;
        // methods
        public void jspInit() {
            System.out.println("demo01 - jspInit() called.");
        }
        public void jspDestroy() {
            System.out.println("demo01 - jspDestroy() called.");
        }
    %>
    <h1>Hello DMC!!</h1>
    <% count++; %>
    <%
        if(count % 2 == 0)
            out.println("Even Count: " + count);
        else
            out.println("Odd Count: " + count);
    %>
    <br/><br/>
    Current Date & Time: <%= new Date() %>
</body>
</html>
