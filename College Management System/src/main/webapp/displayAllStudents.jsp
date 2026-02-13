<%@ page import="java.util.*,com.wipro.college.bean.CollegeBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>All Student Records</title>
</head>
<body>

<h2>All Student Records</h2>

<%
    List<CollegeBean> list = (List<CollegeBean>) request.getAttribute("studentList");

    if(list == null || list.isEmpty()){
%>
        <h3>No records available!</h3>
<%
    } else {
        for(CollegeBean bean : list){
%>

<hr>
Record ID: <%= bean.getRecordId() %> <br>
Student Name: <%= bean.getStudentName() %> <br>
Department: <%= bean.getDepartment() %> <br>
Year: <%= bean.getYear() %> <br>
Admission Date: <%= bean.getAdmissionDate() %> <br>
Age: <%= bean.getAge() %> <br>
Remarks: <%= bean.getRemarks() %> <br>

<%
        }
    }
%>

</body>
</html>
