<%@page import="com.mvc.controller.Student"%>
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
<h1>this is index page</h1>
<% int id=(int)request.getAttribute("id");
String name = (String) request.getAttribute("name");
List<Integer> l=(List<Integer>) request.getAttribute("list");
double height=(double)request.getAttribute("height");
Student s=(Student)request.getAttribute("student");

List<Student> st=(List<Student>) request.getAttribute("list1");
%>

<h1>
the id is <%=id%>
</h1>

<h1>
the name is <%=name%>
</h1>

<h1>
the id is <%for(int num:l){%>
<%=num %>
<% } %>
</h1>

<h1>the height is<%=height%> </h1>

<h1>Student info:</h1>
the id is <%= s.getId()%>
the name is <%= s.getName() %>


<h1>
student info <%for(Student student:st){%>
<%=student.getId() %>
<%=student.getName() %>
<% } %>
</h1>

</body>
</html>