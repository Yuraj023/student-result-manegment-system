/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.yuvi.dao;

import com.yuvi.model.Result;
import com.yuvi.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResultDAO {

    public boolean addResult(Result r) {
        String sql = "INSERT INTO results (roll_no, subject, marks) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getStudentRoll());
            ps.setString(2, r.getSubject());
            ps.setInt(3, r.getMarks());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

public List<Result> getResultsByRoll(String roll) {
    List<Result> list = new ArrayList<>();
    String sql = "SELECT roll_no, subject, marks FROM results WHERE roll_no = ? ORDER BY subject";
    try (Connection conn = DBUtil.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, roll.trim()); // trim spaces
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Result r = new Result();
                r.setStudentRoll(rs.getString("roll_no"));
                r.setSubject(rs.getString("subject"));
                r.setMarks(rs.getInt("marks"));
                list.add(r);
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}


    public boolean updateResult(Result r) {
        String sql = "UPDATE results SET subject = ?, marks = ?, term = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getSubject());
            ps.setInt(2, r.getMarks());
            ps.setString(3, r.getTerm());
            ps.setInt(4, r.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteResult(int id) {
        String sql = "DELETE FROM results WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
