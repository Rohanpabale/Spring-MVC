<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>login success</h1>
	<%
	String username = (String) request.getAttribute("username");
	String password = (String) request.getAttribute("password");
	%>
	<h1>
		Hello...! username is :
		<%=username%>
		password is :
		<%=password%>
	</h1>
</body>
</html>