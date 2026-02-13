<%@ page import="com.wipro.college.bean.CollegeBean" %>
<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
<title>Student Details</title>
</head>
<body>

<h2>Student Record</h2>

<%
    String message = (String) request.getAttribute("message");
    CollegeBean bean = (CollegeBean) request.getAttribute("collegeBean");

    if (message != null) {
%>
        <h3 style="color:red;"><%= message %></h3>
<%
    } else if (bean != null) {
%>

        Name: <%= bean.getStudentName() %><br><br>
        Department: <%= bean.getDepartment() %><br><br>
        Year: <%= bean.getYear() %><br><br>
        Admission Date: <%= bean.getAdmissionDate() %><br><br>
        Age: <%= bean.getAge() %><br><br>
        Remarks: <%= bean.getRemarks() %><br><br>

<%
    }
%>

<br>
<a href="menu.html">Go Back</a>

</body>
</html>
