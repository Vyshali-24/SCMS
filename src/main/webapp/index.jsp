<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>SCMS - Student Registration</title>
</head>
<body>
    <h1>Student Course Management System</h1>
    <h2>Student Registration Form</h2>

    <form action="hello" method="post">
        <label for="name">Student Name:</label><br>
        <input type="text" id="name" name="name" required><br><br>

        <label for="course">Course:</label><br>
        <input type="text" id="course" name="course" required><br><br>

        <input type="submit" value="Register">
    </form>
</body>
</html>
