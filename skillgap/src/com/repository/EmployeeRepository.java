package com.repository;

import com.dto.CourseDto;
import com.dto.EnrollmentDto;
import com.dto.SkillDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    public List<SkillDto> getSkills(int userId) {
        List<SkillDto> list = new ArrayList<>();
        String sql = "select s.name, es.current_level, es.last_assessed " +
                "from employee_skill es " +
                "join skill s on es.skill_id = s.id " +
                "join employee e on es.employee_id = e.id " +
                "where e.app_user_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                list.add(new SkillDto(
                        rst.getString("name"),
                        rst.getInt("current_level"),
                        rst.getString("last_assessed")));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return list;
    }

    // courses for skills below level 3, leaving out courses already taken
    public List<CourseDto> getRecommendedCourses(int userId) {
        List<CourseDto> list = new ArrayList<>();
        String sql = "select distinct c.id, c.title, c.provider, c.duration_hour " +
                "from employee e " +
                "join employee_skill es on es.employee_id = e.id " +
                "join course_skill cs on cs.skill_id = es.skill_id " +
                "join course c on cs.course_id = c.id " +
                "where e.app_user_id = ? and es.current_level < 3 " +
                "and c.id not in (select course_id from enrollment where app_user_id = ?)";
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, userId);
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

    public void enroll(int userId, int courseId) {
        String sql = "insert into enrollment(status, start_date, completion_percentage, app_user_id, course_id) " +
                "values ('ENROLLED', curdate(), 0, ?, ?)";
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setInt(2, courseId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public List<EnrollmentDto> getEnrollments(int userId) {
        List<EnrollmentDto> list = new ArrayList<>();
        String sql = "select c.title, en.status, en.completion_percentage " +
                "from enrollment en " +
                "join course c on en.course_id = c.id " +
                "where en.app_user_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                list.add(new EnrollmentDto(
                        rst.getString("title"),
                        rst.getString("status"),
                        rst.getInt("completion_percentage")));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return list;
    }
}