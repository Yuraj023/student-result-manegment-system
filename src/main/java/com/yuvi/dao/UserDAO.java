/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.yuvi.dao;

import com.yuvi.model.User;
import com.yuvi.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // Add new user for login
    public boolean addUser(String username, String password, String role) {
        try (Connection conn = DBUtil.getConnection()) {
            String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace(System.out);
            return false;
        }
    }

    // Check login credentials

    public User login(String username, String password) {
    if (username == null || password == null) {
        return null; // safety check
    }

    username = username.trim();
    password = password.trim();

    String sql = "SELECT id, username, role FROM users WHERE username=? AND password=?";

    try (Connection conn = DBUtil.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, username);
        ps.setString(2, password); // NOTE: For demo only, use hashing in real projects!

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                // ✅ return User object with data
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("role")
                );
            }
        }
    } catch (SQLException e) {
        e.printStackTrace(System.out); // log for debugging
    }
    return null; // invalid credentials
}

}


