package com.educampus;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.owasp.encoder.Encode;
import java.io.*;
import java.sql.*;

@WebServlet("/forum/post")
public class ForumServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String comment = req.getParameter("comment");
        try (Connection c = DBConnector.getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO forum_posts(author, comment) VALUES (?, ?)")) {
            ps.setString(1, "student1");
            ps.setString(2, comment);
            ps.executeUpdate();
            resp.sendRedirect("/forum/post");
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to save comment.");
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html; charset=UTF-8");
        resp.setHeader("Content-Security-Policy", "default-src 'self'; script-src 'self'");
        PrintWriter out = resp.getWriter();

        try (Connection c = DBConnector.getConnection();
             ResultSet rs = c.createStatement().executeQuery("SELECT author, comment FROM forum_posts")) {
            while (rs.next()) {
                // FIXED: Context-aware HTML encoding neutralizes script payloads
                String safeAuthor = Encode.forHtml(rs.getString("author"));
                String safeComment = Encode.forHtml(rs.getString("comment"));
                out.println("<p><b>" + safeAuthor + ":</b> " + safeComment + "</p>");
            }
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to load forum.");
        }
    }
}
