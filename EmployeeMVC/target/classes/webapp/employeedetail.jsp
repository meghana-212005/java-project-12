<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Details</title>
</head>
<body>

<h2>Registration Status</h2>

<%
String msg = (String) request.getAttribute("msg");

if(msg != null){
    out.println("<h3>" + msg + "</h3>");
} else {
    out.println("<h3>No data received</h3>");
}
%>

<br>
<a href="employeeregister.jsp">Register Another Employee</a>

</body>
</html>