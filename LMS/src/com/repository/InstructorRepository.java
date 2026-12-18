package com.repository;

import com.dto.CourseDto;
import com.dto.CourseLearnerStatDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InstructorRepository {

    public int getInstructorIdByUsername(String username) {
        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select i.id
                    from instructor i
                    JOIN user u ON i.user_id = u.id
                    where u.username = ?
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, username);
            ResultSet rst = stmt.executeQuery();
            if (rst.next()) {
                return rst.getInt("id");
            }
        } catch (SQLException e) {
            System.out.println("Operation denied");
        }
        return -1;
    }

    public List<CourseDto> getCoursesByInstructorId(int instructorId) {
        List<CourseDto> list = new ArrayList<>();
        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                    where c.instructor_id = ?
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, instructorId);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getDouble("fee"),
                        rst.getString("instructor_name"),
                        rst.getString("department_name")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            System.out.println("Operation denied");
        }
        return list;
    }

    public List<CourseLearnerStatDto> getCourseLearnerStats(int instructorId) {
        List<CourseLearnerStatDto> list = new ArrayList<>();
        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select c.name as course_name, count(lc.id) as number_of_learners
                    from course c
                    LEFT JOIN learner_course lc ON lc.course_id = c.id
                    where c.instructor_id = ?
                    group by c.id, c.name
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, instructorId);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                CourseLearnerStatDto dto = new CourseLearnerStatDto(
                        rst.getString("course_name"),
                        rst.getInt("number_of_learners")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            System.out.println("Operation denied");
        }
        return list;
    }
}