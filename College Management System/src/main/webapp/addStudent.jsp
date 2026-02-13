<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
    <title>Add Student Record</title>
</head>
<body>

<h2>Add Student Record</h2>

<form action="MainServlet" method="post">

    <!-- Hidden Field -->
    <input type="hidden" name="operation" value="newRecord">

    Student Name:
    <input type="text" name="studentName" required>
    <br><br>

    Department:
    <input type="text" name="department" required>
    <br><br>

    Year:
    <input type="text" name="year">
    <br><br>

    Admission Date:
    <input type="date" name="admissionDate" required>
    <br><br>

    Age:
    <input type="number" name="age">
    <br><br>

    Remarks:
    <input type="text" name="remarks">
    <br><br>

    <input type="submit" value="Add Record">

</form>

</body>
</html>
