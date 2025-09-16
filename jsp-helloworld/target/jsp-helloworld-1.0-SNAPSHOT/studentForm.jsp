<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Student</title>
</head>
<body>
    <h2>Add Student</h2>
    <form action="students" method="post">
        ID: <input type="text" name="id" required><br><br>
        Name: <input type="text" name="name" required><br><br>
        <input type="submit" value="Add Student">
    </form>

    <br>
    <!-- ✅ Back to list link -->
    <a href="students">Back to Student List</a>
</body>
</html>
