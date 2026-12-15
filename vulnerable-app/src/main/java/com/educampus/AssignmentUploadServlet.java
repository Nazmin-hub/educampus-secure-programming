package com.educampus;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet("/student/assignment/upload")
@MultipartConfig
public class AssignmentUploadServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            Part filePart = req.getPart("file");
            String fileName = filePart.getSubmittedFileName(); // FLAW 3: Trusts client filename
            // Writes directly into public web root (allows shell.jsp or ../../bin/shell.jsp)
            String uploadPath = getServletContext().getRealPath("/uploads/") + File.separator + fileName;
            filePart.write(uploadPath);
            resp.getWriter().println("Uploaded to: " + uploadPath);
        } catch (Exception e) { e.printStackTrace(resp.getWriter()); }
    }
}
