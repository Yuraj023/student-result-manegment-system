package com.yuvi.servlet;

import com.yuvi.util.Auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "TeacherDashboardServlet", urlPatterns = {"/teacher-dashboard"})
public class TeacherDashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!Auth.isLoggedIn(req) || !Auth.hasRole(req, "teacher")) {
            resp.sendRedirect("login");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/teacher-dashboard.jsp").forward(req, resp);
    }
}
