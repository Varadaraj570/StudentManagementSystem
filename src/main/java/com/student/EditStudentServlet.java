package com.student;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/EditStudentServlet")
public class EditStudentServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    response.setContentType("text/html");
	    PrintWriter out = response.getWriter();

	    int id = Integer.parseInt(request.getParameter("id"));

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");

	        Connection con = DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/college",
	                "root",
	                "root123"
	        );

	        PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE id=?");
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            out.println("<html><head>");
	            out.println("<style>");
	            out.println("body { font-family: Arial; background:#f4f4f4; text-align:center; }");
	            out.println("form { background:white; padding:20px; display:inline-block; margin-top:50px; }");
	            out.println("input { margin:10px; padding:8px; }");
	            out.println("</style>");
	            out.println("</head><body>");

	            out.println("<h2>Edit Student</h2>");
	            out.println("<form action='UpdateStudentServlet' method='post'>");

	            out.println("ID: <input type='text' name='id' value='" + rs.getInt("id") + "' readonly><br>");
	            out.println("Name: <input type='text' name='name' value='" + rs.getString("name") + "'><br>");
	            out.println("Marks: <input type='text' name='marks' value='" + rs.getInt("marks") + "'><br>");

	            out.println("<input type='submit' value='Update'>");
	            out.println("</form>");

	            out.println("</body></html>");
	        }

	        con.close();

	    } catch (Exception e) {
	        out.println(e);   // ✅ REQUIRED
	    }
	}
}