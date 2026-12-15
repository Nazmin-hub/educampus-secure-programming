package com.educampus;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/analytics/grades")
public class GradeAnalyticsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        PrintWriter out = resp.getWriter();
        int courseId;
        try {
            courseId = Integer.parseInt(req.getParameter("course_id")); // Strict integer validation
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid course_id.");
            return;
        }

        // FIXED: Parameterized PreparedStatement prevents SQL Injection
        String sql = "SELECT student_id, course_id, grade FROM grades WHERE course_id = ?";
        try (Connection c = DBConnector.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.println("Student: " + rs.getInt(1) + " | Course: " + rs.getInt(2) + " | Grade: " + rs.getString(3));
                }
            }
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error retrieving analytics.");
        }
    }
}
