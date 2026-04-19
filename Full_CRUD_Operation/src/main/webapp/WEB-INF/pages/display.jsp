<%@page import="com.mvc.entity.Student"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>display page</h1>
	<%
	List<Student> listOfStudent = (List<Student>) request.getAttribute("listOfStudent");
	String path = request.getContextPath();
	%>

	<table border="1">
		<tr>
			<th>Student Id</th>
			<th>Student name</th>
			<th>Student marks</th>
			<th>Student college Name</th>
			<th>Student branch</th>
			<th>update</th>
			<th>delete</th>
		</tr>

		<%
		for (Student s : listOfStudent) {
		%>

		<tr>
			<td><%=s.getId()%></td>

			<td><%=s.getName()%></td>

			<td><%=s.getMarks()%></td>

			<td><%=s.getCollegeName()%></td>

			<td><%=s.getBranch()%></td>

			<td><a href="<%=path%>/update/<%=s.getId()%>">update</a></td>
			<td><a href="<%=path%>/delete/<%=s.getId()%>">delete</a></td>
		</tr>
		<%
		}
		%>


	</table>

	<a href="<%=request.getContextPath()%>/index">go to home page</a>
</body>
</html>