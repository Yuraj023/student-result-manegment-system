package com.yuvi.dao;

import com.yuvi.model.Student;
import com.yuvi.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentDAO {

    public Map<String, String> getStudentInfo(String rollNo) {
        Map<String, String> info = null;
        String sql = "SELECT roll_no, name, class FROM students WHERE roll_no=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rollNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                info = new HashMap<>();
                info.put("rollNo", rs.getString("roll_no"));
                info.put("name", rs.getString("name"));
                info.put("class", rs.getString("class"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return info;
    }

public boolean deleteStudentByRoll(String rollNo, String username) {
    String getNameSQL = "SELECT name FROM students WHERE roll_no = ?";
    String deleteStudentSQL = "DELETE FROM students WHERE roll_no = ?";
    String deleteUserSQL = "DELETE FROM users WHERE username = ?";

    try (Connection conn = DBUtil.getConnection()) {
        conn.setAutoCommit(false);

        // Get student name
        String name = null;
        try (PreparedStatement ps = conn.prepareStatement(getNameSQL)) {
            ps.setString(1, rollNo.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) name = rs.getString("name");
            }
        }

        if (name == null) return false;

        // Convert student name to username format (e.g., "Ananya Singh" -> "ananya.singh")
        String derivedUsername = name.toLowerCase().replace(" ", ".");

        // Delete from students
        try (PreparedStatement ps = conn.prepareStatement(deleteStudentSQL)) {
            ps.setString(1, rollNo.trim());
            ps.executeUpdate();
        }

        // Delete from users - use the derived username format
        try (PreparedStatement ps = conn.prepareStatement(deleteUserSQL)) {
            ps.setString(1, derivedUsername); // Use derived username instead of raw name
            ps.executeUpdate();
        }

        conn.commit();
        return true;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}



    public List<Student> getAllStudents() {
    List<Student> list = new ArrayList<>();
    String sql = "SELECT roll_no, name, class FROM students ORDER BY roll_no";
    try (Connection conn = DBUtil.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Student s = new Student();
            s.setRoll(rs.getString("roll_no"));        // <-- corrected
            s.setName(rs.getString("name"));
            s.setStudentClass(rs.getString("class"));
            list.add(s);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}

    // Add student and create user login
 public boolean addStudent(Student student) {
    String studentSQL = "INSERT INTO students (roll_no, name, class) VALUES (?, ?, ?)";

    try (Connection conn = DBUtil.getConnection();
         PreparedStatement ps = conn.prepareStatement(studentSQL)) {

        // Insert into students table
        ps.setString(1, student.getRoll());
        ps.setString(2, student.getName());
        ps.setString(3, student.getStudentClass());
        ps.executeUpdate();

        return true;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
 }

}

