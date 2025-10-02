package com.yuvi.servlet;

import com.yuvi.dao.MarksDAO;
import com.yuvi.dao.StudentDAO; // Add this import
import com.yuvi.util.Auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "UploadMarksServlet", urlPatterns = {"/upload-marks"})
public class UploadMarksServlet extends HttpServlet {
    private MarksDAO marksDAO;
    private StudentDAO studentDAO; // Add StudentDAO

    @Override
    public void init() throws ServletException {
        marksDAO = new MarksDAO();
        studentDAO = new StudentDAO(); // Initialize StudentDAO
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!Auth.isLoggedIn(req) || !Auth.hasRole(req, "teacher")) {
            resp.sendRedirect("login");
            return;
        }

        String rollNo = req.getParameter("rollNo");
        String subject = req.getParameter("subject");
        String marksStr = req.getParameter("marks");

        // Validate if student exists BEFORE uploading marks
        if (studentDAO.getStudentInfo(rollNo) == null) {
            req.setAttribute("error", "Student with roll number " + rollNo + " does not exist. Please check the roll number.");
            req.getRequestDispatcher("/WEB-INF/views/teacher-dashboard.jsp").forward(req, resp);
            return;
        }

        try {
            int marks = Integer.parseInt(marksStr);
            boolean success = marksDAO.uploadMarks(rollNo, subject, marks);

            if (success) {
                resp.sendRedirect("teacher-dashboard?ok=1");
            } else {
                req.setAttribute("error", "Failed to upload marks.");
                req.getRequestDispatcher("/WEB-INF/views/teacher-dashboard.jsp").forward(req, resp);
            }
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Invalid marks value. Please enter numbers only.");
            req.getRequestDispatcher("/WEB-INF/views/teacher-dashboard.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("error", "Error: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/teacher-dashboard.jsp").forward(req, resp);
        }
    }
}