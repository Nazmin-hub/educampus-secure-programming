package com.educampus;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.nio.file.*;
import java.util.UUID;

@WebServlet("/student/assignment/upload")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024) // 5MB limit
public class AssignmentUploadServlet extends HttpServlet {
    // Store OUTSIDE the public Tomcat web root
    private static final Path SAFE_DIR = Paths.get("/var/educampus/private_uploads").toAbsolutePath().normalize();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            Part filePart = req.getPart("file");
            String submitted = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

            if (!submitted.toLowerCase().endsWith(".pdf")) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Only PDF files are permitted.");
                return;
            }

            // Validate PDF magic bytes (%PDF)
            byte[] header = new byte[4];
            try (InputStream in = filePart.getInputStream()) {
                if (in.read(header) != 4 || !new String(header).equals("%PDF")) {
                    resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid PDF file signature.");
                    return;
                }
            }

            Files.createDirectories(SAFE_DIR);
            Path target = SAFE_DIR.resolve(UUID.randomUUID() + ".pdf").normalize();
            if (!target.startsWith(SAFE_DIR)) {
                throw new SecurityException("Path traversal blocked.");
            }

            try (InputStream in = filePart.getInputStream()) {
                Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
            }
            resp.getWriter().println("Assignment uploaded securely.");
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Upload failed.");
        }
    }
}
