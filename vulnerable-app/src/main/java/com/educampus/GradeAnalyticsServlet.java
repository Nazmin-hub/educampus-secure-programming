package com.educampus;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/analytics/grades")
public class GradeAnalyticsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("course_id");
        PrintWriter out = resp.getWriter();
        // FLAW 5: String concatenation allows ?course_id=101 OR 1=1
        String sql = "SELECT student_id, course_id, grade FROM grades WHERE course_id = " + id;
        try (Connection c = DBConnector.getConnection();
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                out.println("Student: " + rs.getInt(1) + " | Course: " + rs.getInt(2) + " | Grade: " + rs.getString(3));
            }
        } catch (Exception e) { e.printStackTrace(out); }
    }
}
