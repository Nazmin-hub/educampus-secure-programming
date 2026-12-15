package com.educampus;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.logging.*;

@WebServlet("/api/grades/update")
public class GradeUpdateServlet extends HttpServlet {
    private static final Logger LOG = Logger.getLogger(GradeUpdateServlet.class.getName());

    private String sanitizeForLog(String input) {
        return input == null ? "null" : input.replaceAll("[\\r\\n\\t]", "_");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String studentId = req.getParameter("student_id");
        String grade = req.getParameter("grade");

        // FIXED: Strip CR/LF before writing to audit logs
        LOG.info("Grade update requested for student=" + sanitizeForLog(studentId)
                + " grade=" + sanitizeForLog(grade));
        try {
            int id = Integer.parseInt(studentId);
            resp.getWriter().println("Grade updated for student " + id);
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid student ID format.");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Internal error updating grade", e); // Log internally only
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An internal error occurred.");
        }
    }
}
