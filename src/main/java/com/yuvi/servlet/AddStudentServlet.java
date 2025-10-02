    package com.yuvi.servlet;

import com.yuvi.dao.StudentDAO;
import com.yuvi.dao.UserDAO;
import com.yuvi.model.Student;
import com.yuvi.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "AddStudentServlet", urlPatterns = {"/add-student"})
public class AddStudentServlet extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/add-student.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Get form parameters
        String username = request.getParameter("username");
        String roll = request.getParameter("roll");
        String name = request.getParameter("name");
        String studentClass = request.getParameter("class");
        String password = request.getParameter("password");

        Student student = new Student();
        student.setRoll(roll);
        student.setName(name);
        student.setStudentClass(studentClass);
        
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);


        // Create DAO instances
        StudentDAO studentDAO = new StudentDAO();
        UserDAO userDAO = new UserDAO();

        // First, insert into students table
        boolean studentAdded = studentDAO.addStudent(student);

        // If student added successfully, insert into users table
        boolean userAdded = false;
        if (studentAdded) {
           userAdded = userDAO.addUser(user.getUsername(), user.getPassword(), "student");
        }

        // Set messages based on results
        if (studentAdded && userAdded) {
            request.setAttribute("msg", "success");
        } else {
           request.setAttribute("msg", "exception");
            request.setAttribute("roll", roll);
            request.setAttribute("name", name);
            request.setAttribute("studentClass", studentClass);
            request.setAttribute("username", username);
            request.setAttribute("password", password);
        }


        request.getRequestDispatcher("/WEB-INF/views/add-student.jsp").forward(request, response);
    }
}
