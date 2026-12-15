package com.educampus;
import jakarta.servlet.http.*;

public class SessionManager {
    public static void createUserSession(HttpServletRequest req, String username) {
        HttpSession oldSession = req.getSession(false);
        if (oldSession != null) {
            oldSession.invalidate(); // FIXED: Prevent Session Fixation
        }
        HttpSession newSession = req.getSession(true);
        newSession.setMaxInactiveInterval(15 * 60); // FIXED: 15-minute idle timeout
        newSession.setAttribute("user", username);
    }
}
