<%@page import="com.mvc.entity.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>update form</h1>
<%
Student student=(Student) request.getAttribute("student");
%>

<form action="updateSuccess" method="post">
<input type="text" placeholder="enter id" name="id" value="<%=student.getId()%>" readonly="readonly"> <br> <br>
<input type="text" placeholder="enter name" name="name" value="<%=student.getName()%>"> <br> <br>
<input type="text" placeholder="enter marks" name="marks" value="<%=student.getMarks()%>">> <br> <br>
<input type="text" placeholder="enter college name" name="collegeName" value="<%=student.getCollegeName()%>">> <br> <br>
<input type="text" placeholder="enter branch" name="branch" value="<%=student.getBranch()%>">> <br> <br>
<button type="submit">update Student</button>
</form>
</body>
</html>