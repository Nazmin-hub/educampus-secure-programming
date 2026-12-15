package com.educampus;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.logging.Logger;

@WebServlet("/api/grades/update")
public class GradeUpdateServlet extends HttpServlet {
    private static final Logger LOG = Logger.getLogger(GradeUpdateServlet.class.getName());

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String studentId = req.getParameter("student_id");
        String grade = req.getParameter("grade");
        // FLAW 4a: Unsanitized input allows CRLF (\r\n) Log Forging
        LOG.info("Grade update requested for student=" + studentId + " grade=" + grade);
        try {
            int id = Integer.parseInt(studentId); // Triggers NumberFormatException on bad input
            resp.getWriter().println("Updated student " + id);
        } catch (Exception e) {
            // FLAW 4b: Leaks full Java stack trace to HTTP response
            resp.setStatus(500);
            e.printStackTrace(resp.getWriter());
        }
    }
}
