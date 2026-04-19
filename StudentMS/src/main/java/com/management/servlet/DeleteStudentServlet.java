package com.management.servlet;

import com.management.dao.StudentDAO;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String rollNo = request.getParameter("rollNo");
        if (rollNo != null && !rollNo.isEmpty()) {
            new StudentDAO().deleteStudentByRollNo(rollNo);
        }
        response.sendRedirect("index.jsp");
    }
}