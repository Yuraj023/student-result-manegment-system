package com.yuvi.servlet;

import com.yuvi.model.User;
import com.yuvi.dao.UserDAO;
import com.yuvi.util.Auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();  //  Use UserDAO instead of StudentDAO

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form parameters safely
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username != null) username = username.trim();
        if (password != null) password = password.trim();

        // Call DAO for login check
        User user = userDAO.login(username, password);

        if (user != null) {
            // ✅ Store user in session
            Auth.login(request, user.getId(), user.getUsername(), user.getRole());

            // Redirect based on role
            if ("teacher".equalsIgnoreCase(user.getRole())) {
                response.sendRedirect("teacher-dashboard");
            } else if ("student".equalsIgnoreCase(user.getRole())) {
                response.sendRedirect("student-dashboard");
            } else {
                // If role is unexpected
                request.setAttribute("error", "Unknown role: " + user.getRole());
                request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            }
        } else {
            // Invalid login
            request.setAttribute("error", "Invalid credentials");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }
}
