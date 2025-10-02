/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.yuvi.servlet;

import com.yuvi.dao.StudentDAO;
import com.yuvi.util.Auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "RemoveStudentServlet", urlPatterns = {"/remove-student"})
public class RemoveStudentServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!Auth.isLoggedIn(req) || !Auth.hasRole(req, "teacher")) {
            resp.sendRedirect("login");
            return;
        }

        // Load all existing students
        req.setAttribute("students", studentDAO.getAllStudents());
        req.getRequestDispatcher("/WEB-INF/views/remove-student.jsp").forward(req, resp);
    }

@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    if (!Auth.isLoggedIn(req) || !Auth.hasRole(req, "teacher")) {
        resp.sendRedirect("login");
        return;
    }

    String rollNo = req.getParameter("rollno");
    String manualRoll = req.getParameter("manualRoll");
    String username = req.getParameter("username"); // This will be null from your current JSP

    System.out.println("DEBUG: rollNo=" + rollNo + ", manualRoll=" + manualRoll + ", username=" + username);

    // Prefer manual entry if provided
    if (manualRoll != null && !manualRoll.trim().isEmpty()) {
        rollNo = manualRoll.trim();
    }

    boolean deleted = false;

    // Only check for rollNo - username will be derived in DAO
    if (rollNo != null && !rollNo.isEmpty()) {
        rollNo = rollNo.trim();
        // Pass empty username, DAO will derive it from student name
        deleted = studentDAO.deleteStudentByRoll(rollNo, username != null ? username : "");
    }

    if (deleted) {
        req.setAttribute("success", "Student " + rollNo + " removed successfully.");
    } else {
        req.setAttribute("error", "Failed to remove student. Roll number or username may not exist.");
    }

    // Reload students after deletion
    req.setAttribute("students", studentDAO.getAllStudents());
    req.getRequestDispatcher("/WEB-INF/views/remove-student.jsp").forward(req, resp);
}
}
