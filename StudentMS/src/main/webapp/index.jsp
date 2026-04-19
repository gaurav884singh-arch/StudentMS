<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="com.management.dao.StudentDAO, com.management.model.Student, java.util.List" %>

<%
    StudentDAO dao = new StudentDAO();
    List<Student> students = dao.getAllStudents();
    request.setAttribute("students", students);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Management</title>
    <style>
        body { font-family: Arial; margin: 30px; }
        .form { background: #f2f2f2; padding: 15px; margin-bottom: 20px; }
        table, th, td { border: 1px solid #ccc; border-collapse: collapse; padding: 8px; }
        .delete-btn { background: red; color: white; border: none; padding: 5px 10px; }
        button { background: green; color: white; border: none; padding: 8px 15px; }
    </style>
</head>
<body>
    <h2>Student Management System (MongoDB Atlas)</h2>
    <div class="form">
        <h3>Add Student</h3>
        <form action="addStudent" method="post">
            Roll No: <input type="text" name="rollNo" required />
            Name: <input type="text" name="name" required />
            Email: <input type="email" name="email" />
            Course: <input type="text" name="course" />
            <button type="submit">Add</button>
        </form>
    </div>
    <h3>Student List</h3>
    <table>
        <tr><th>Roll No</th><th>Name</th><th>Email</th><th>Course</th><th>Action</th></tr>
        <c:forEach var="s" items="${students}">
            <tr>
                <td>${s.rollNo}</td>
                <td>${s.name}</td>
                <td>${s.email}</td>
                <td>${s.course}</td>
                <td><a href="deleteStudent?rollNo=${s.rollNo}" onclick="return confirm('Delete?')"><button class="delete-btn">Delete</button></a></td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>