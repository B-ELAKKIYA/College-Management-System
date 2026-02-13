package com.wipro.college.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.college.bean.CollegeBean;
import com.wipro.college.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    Administrator admin = new Administrator();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String operation = request.getParameter("operation");

            if ("newRecord".equals(operation)) {

                CollegeBean bean = new CollegeBean();

                bean.setStudentName(request.getParameter("studentName"));
                bean.setDepartment(request.getParameter("department"));
                bean.setYear(request.getParameter("year"));

                Date date = new SimpleDateFormat("yyyy-MM-dd")
                        .parse(request.getParameter("admissionDate"));

                bean.setAdmissionDate(date);
                bean.setAge(Integer.parseInt(request.getParameter("age")));
                bean.setRemarks(request.getParameter("remarks"));

                String result = admin.addRecord(bean);

                if ("FAIL".equals(result))
                    response.sendRedirect("error.html");
                else
                    response.sendRedirect("success.html");
            }
            else if ("viewRecord".equals(operation)) {

                String name = request.getParameter("studentName");

                Date date = new SimpleDateFormat("yyyy-MM-dd")
                        .parse(request.getParameter("admissionDate"));

                CollegeBean bean = admin.viewRecord(name, date);

                if (bean == null) {
                    request.setAttribute("message",
                            "No matching record found!");
                } else {
                    request.setAttribute("collegeBean", bean);
                }

                RequestDispatcher rd =
                        request.getRequestDispatcher("displayStudent.jsp");
                rd.forward(request, response);
            }
            else if ("viewAllRecords".equals(operation)) {

                List<CollegeBean> list = admin.viewAllRecords();

                request.setAttribute("studentList", list);

                RequestDispatcher rd =
                        request.getRequestDispatcher("displayAllStudents.jsp");
                rd.forward(request, response);
            }

        } catch (Exception e) {
            response.sendRedirect("error.html");
        }
    }
}
