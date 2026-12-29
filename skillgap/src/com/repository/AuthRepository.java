package com.repository;

import com.dto.UserDto;
import com.enums.Role;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthRepository {

    public UserDto login(String email, String password) {
        String sql = "select id, full_name, role from app_user " +
                "where email = ? and password = ? and is_active = 1";
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, password);
            ResultSet rst = stmt.executeQuery();
            if (rst.next()) {
                return new UserDto(
                        rst.getInt("id"),
                        rst.getString("full_name"),
                        Role.valueOf(rst.getString("role")));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return null;
    }
}