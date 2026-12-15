# educampus-secure-programming
TTTN3133 Secure Programming Group Project - Case Study 3 (EduCampus)

# EduCampus Integrated Student Portal — Secure Programming (TTTN3133)

## System Architecture & Data Flow Diagram (DFD)

```mermaid
flowchart LR
    subgraph TB1["Trust Boundary 1: Untrusted External Zone"]
        Student(["Student / Attacker Browser"])
        Faculty(["Faculty Browser"])
    end

    subgraph TB2["Trust Boundary 2: Application Zone (Apache Tomcat)"]
        Auth["SessionManager.java\n(Flaw 2: Session Fixation)"]
        Forum["ForumServlet\n(Flaw 1: Stored XSS)"]
        Upload["AssignmentUploadServlet\n(Flaw 3: File Upload / Path Traversal)"]
        GradeUp["GradeUpdateServlet\n(Flaw 4: Stack Leaks / Log Forging)"]
        Analytics["GradeAnalyticsServlet\n(Flaw 5: SQL Injection)"]
        DBConn["DBConnector.class\n(Flaw 6: Hardcoded Password)"]
        FS[("Web Root & Audit Logs")]
    end

    subgraph TB3["Trust Boundary 3: Trusted Data Zone"]
        DB[("EduCampus Relational DB")]
    end

    Student -- "1. Login / JSESSIONID" --> Auth
    Student -- "2. Forum Comment" --> Forum
    Student -- "3. Upload File" --> Upload
    Faculty -- "4. Update Grade" --> GradeUp
    Student -- "5. ?course_id=..." --> Analytics

    Upload --> FS
    GradeUp --> FS
    GradeUp -. "HTTP 500 Stack Trace" .-> Faculty

    Forum --> DBConn
    GradeUp --> DBConn
    Analytics --> DBConn
    Auth --> DBConn
    DBConn --> DB
```

## Project Structure
* `sql/schema.sql` — MySQL database schema and sample student grade records.
* `vulnerable-app/` — Original insecure Java Servlets containing all 6 case study flaws.
* `patched-app/` — Hardened Java Servlets with secure coding mitigations.
* `.github/workflows/semgrep.yml` — Automated SAST security audit pipeline via Semgrep.

## Setup & Deployment Guide
1. **Database Setup:**
   Import `sql/schema.sql` into your local MySQL server.
2. **Environment Variables (Required for `patched-app`):**
   ```bash
   export EDUCAMPUS_DB_URL="jdbc:mysql://localhost:3306/educampus"
   export EDUCAMPUS_DB_USER="db_admin"
   export EDUCAMPUS_DB_PASS="your_secure_password"
