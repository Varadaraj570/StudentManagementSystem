package com.student;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ViewStudentServlet")
public class ViewStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head>");
        out.println("<title>Student List</title>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head><body class='bg-light'>");

        out.println("<div class='container mt-5'>");
        out.println("<h2 class='text-center mb-4'>Student List</h2>");

        out.println("<table class='table table-bordered table-striped text-center'>");
        out.println("<thead class='table-dark'>");
        out.println("<tr><th>ID</th><th>Name</th><th>Marks</th><th>Action</th></tr>");
        out.println("</thead><tbody>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "root123"
            );

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            while (rs.next()) {
                int id = rs.getInt("id");

                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getInt("marks") + "</td>");

                out.println("<td>");
                out.println("<a href='EditStudentServlet?id=" + id + "' class='btn btn-warning btn-sm'>Edit</a> ");
                out.println("<a href='DeleteStudentServlet?id=" + id + "' class='btn btn-danger btn-sm' onclick='return confirm(\"Are you sure?\")'>Delete</a>");
                out.println("</td>");

                out.println("</tr>");
            }

            con.close();

        } catch (Exception e) {
            out.println(e);
        }

        out.println("</tbody></table>");

        out.println("<div class='text-center'>");
        out.println("<a href='add.html' class='btn btn-primary'>Add New Student</a>");
        out.println("</div>");

        out.println("</div></body></html>");
    }
}