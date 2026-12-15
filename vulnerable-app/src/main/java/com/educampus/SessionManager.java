package com.educampus;
import jakarta.servlet.http.*;

public class SessionManager {
    public static void createUserSession(HttpServletRequest req, String username) {
        // FLAW 2: Reuses existing session ID without regeneration; never expires (-1)
        HttpSession session = req.getSession(true);
        session.setMaxInactiveInterval(-1);
        session.setAttribute("user", username);
    }
}
