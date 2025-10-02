package com.yuvi.servlet;

import com.yuvi.dao.ResultDAO;
import com.yuvi.dao.StudentDAO;
import com.yuvi.model.Result;
import com.yuvi.util.Auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet(name = "ViewResultServlet", urlPatterns = {"/view-result"})
public class ViewResultServlet extends HttpServlet {

    private StudentDAO studentDAO;
    private ResultDAO resultDAO;

    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
        resultDAO = new ResultDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!Auth.isLoggedIn(req) || !Auth.hasRole(req, "student")) {
            resp.sendRedirect("login");
            return;
        }
        String rollNo = (String) req.getSession().getAttribute("studentRollNo");
        if (rollNo == null) {
            req.getRequestDispatcher("/WEB-INF/views/view-result.jsp").forward(req, resp);
            return;
        }
        loadAndForward(rollNo, req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!Auth.isLoggedIn(req) || !Auth.hasRole(req, "student")) {
            resp.sendRedirect("login");
            return;
        }
        String rollNo = req.getParameter("rollNo");
        req.getSession().setAttribute("studentRollNo", rollNo);
        loadAndForward(rollNo, req, resp);
    }

    private void loadAndForward(String rollNo, HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    Map<String, String> studentInfo = studentDAO.getStudentInfo(rollNo);
    if (studentInfo == null) {
        req.setAttribute("error", "Student not found");
        req.getRequestDispatcher("/WEB-INF/views/view-result.jsp").forward(req, resp);
        return;
    }
    req.setAttribute("studentName", studentInfo.get("name"));
    req.setAttribute("studentClass", studentInfo.get("class"));

    List<Result> results = resultDAO.getResultsByRoll(rollNo);

    int total = 0, count = 0;
    List<Map<String, Object>> rows = new ArrayList<>();
    for (Result r : results) {
        Map<String, Object> row = new HashMap<>();
        row.put("subject", r.getSubject());
        row.put("marks", r.getMarks());
        rows.add(row);
        total += r.getMarks();
        count++;
    }
    double avg = count > 0 ? (double) total / count : 0.0;

    req.setAttribute("results", rows);
    req.setAttribute("average", avg);
    req.getRequestDispatcher("/WEB-INF/views/view-result.jsp").forward(req, resp);
    }
}