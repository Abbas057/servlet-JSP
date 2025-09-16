<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<html>
<head><title>Students List</title></head>
<body>
    <h2>Students from Oracle DB</h2>
    <ul>
        <%
            List<String> students = (List<String>) request.getAttribute("students");
            if (students != null && !students.isEmpty()) {
                for (String s : students) {
        %>
                    <li><%= s %></li>
        <%
                }
            } else {
        %>
                <li>No students found</li>
        <%
            }
        %>
    </ul>
    <a href="studentForm.jsp">Add New Student</a>
</body>
</html>
