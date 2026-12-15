package com.educampus;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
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
        } catch (Exception e) { e.printStackTrace(resp.getWriter()); }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        try (Connection c = DBConnector.getConnection();
             ResultSet rs = c.createStatement().executeQuery("SELECT author, comment FROM forum_posts")) {
            while (rs.next()) {
                // FLAW 1: Raw unencoded HTML output executes <script> tags
                out.println("<p><b>" + rs.getString("author") + ":</b> " + rs.getString("comment") + "</p>");
            }
        } catch (Exception e) { e.printStackTrace(out); }
    }
}
