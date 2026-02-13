<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
    <title>View Student Record</title>
</head>
<body>

<h2>View Student Record</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="viewRecord">

    Student Name:
    <input type="text" name="studentName" required>
    <br><br>

    Admission Date:
    <input type="date" name="admissionDate" required>
    <br><br>

    <input type="submit" value="View Record">

</form>

</body>
</html>
