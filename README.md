# Student Result Management System (Jakarta EE 10 / GlassFish 8)

A working Servlet/JSP/JDBC mini-project compatible with **GlassFish 8 (Jakarta EE 10)**.

## Tech Stack
- Java 23, this is web application 
- Jakarta Servlet 6.0, JSP 3.1, JSTL 3 (jakarta.tags)
- MySQL 8 (mysql-connector-j 9.4.0)

## Run (GlassFish 8 in NetBeans)
1) Import DB
   - Open MySQL and run: `src/main/resources/schema.sql`
   - Update DB creds in `src/main/java/com/yuvi/util/DBUtil.java`

2) Open in NetBeans
   - File → Open Project → choose this `srms` (pom.xml exists)

3) Set Server
   - Project Properties → Run → Server: **GlassFish Server** (domain on 8080)
   - Context Path: `/srms`

4) Build & Run
   - Right-click project → Clean and Build
   - Right-click project → Run
   - Open `http://localhost:8080/srms/login`

5) Demo Accounts
   - Teacher: `teacher` / `teacher123`
   - Student: `student` / `student123`

## Notes
- For Tomcat 10+, this will also work.
- Passwords are plain text for demo only. For production, add BCrypt and HTTPS.
