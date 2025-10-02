/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.yuvi.dao;

import com.yuvi.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MarksDAO {

    // Insert or update marks for a student
public boolean uploadMarks(String rollNo, String subject, int marks) {
    String sql = "INSERT INTO results(roll_no, subject, marks) VALUES (?, ?, ?) " +
                 "ON DUPLICATE KEY UPDATE marks = VALUES(marks)";
    
    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, rollNo);
        ps.setString(2, subject);
        ps.setInt(3, marks);
        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        System.out.println("SQL Error Details:");
        System.out.println("Message: " + e.getMessage());
        System.out.println("SQL State: " + e.getSQLState());
        System.out.println("Error Code: " + e.getErrorCode());
        e.printStackTrace();
        return false;
    }
}

    // Optional: Delete marks for a student
    public boolean deleteMarks(String rollNo, String subject) {
        String sql = "DELETE FROM results WHERE roll_no = ? AND subject = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rollNo);
            ps.setString(2, subject);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace(System.out);
            return false;
        }
    }
}

