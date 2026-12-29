package com.repository;

import com.dto.CourseDto;
import com.dto.EmployeeDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    public List<EmployeeDto> getAllEmployees() {
        List<EmployeeDto> list = new ArrayList<>();
        String sql = "select e.id, u.full_name, e.designation, e.department, mu.full_name as manager_name " +
                "from employee e " +
                "join app_user u on e.app_user_id = u.id " +
                "join manager m on e.manager_id = m.id " +
                "join app_user mu on m.app_user_id = mu.id";
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                list.add(new EmployeeDto(
                        rst.getInt("id"),
                        rst.getString("full_name"),
                        rst.getString("designation"),
                        rst.getString("department"),
                        rst.getString("manager_name")));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return list;
    }

    public List<CourseDto> getAllCourses() {
        List<CourseDto> list = new ArrayList<>();
        String sql = "select id, title, provider, duration_hour from course";
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                list.add(new CourseDto(
                        rst.getInt("id"),
                        rst.getString("title"),
                        rst.getString("provider"),
                        rst.getInt("duration_hour")));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return list;
    }
}