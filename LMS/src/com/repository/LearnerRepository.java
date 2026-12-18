package com.repository;

import com.dto.EnrolledCourseDto;
import com.exception.InvalidInputException;
import com.utility.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {

    public int getLearnerIdByUsername(String username) {
        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select l.id
                    from learner l
                    JOIN user u ON l.user_id = u.id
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

    public List<EnrolledCourseDto> getEnrolledCourses(int learnerId) {
        List<EnrolledCourseDto> list = new ArrayList<>();
        try (Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    i.name as instructor_name,
                    lc.date_of_enroll,
                    lc.amount_paid,
                    coalesce(lc.coupon, 'No coupon') as coupon,
                    lc.discount
                    from learner_course lc
                    JOIN course c ON lc.course_id = c.id
                    JOIN instructor i ON c.instructor_id = i.id
                    where lc.learner_id = ?
                    order by lc.date_of_enroll DESC, c.id
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, learnerId);
            ResultSet rst = stmt.executeQuery();
            while (rst.next()) {
                Date date = rst.getDate("date_of_enroll");
                LocalDate dateOfEnroll = (date == null) ? null : date.toLocalDate();
                EnrolledCourseDto dto = new EnrolledCourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getString("instructor_name"),
                        dateOfEnroll,
                        rst.getDouble("amount_paid"),
                        rst.getString("coupon"),
                        rst.getDouble("discount")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            System.out.println("Operation denied");
        }
        return list;
    }

    public void enroll(int learnerId, int courseId, double amountPaid, String coupon) {
        try (Connection con = DBConnection.dbConnect()) {
            CallableStatement callableStatement = con.prepareCall("{CALL enroll(?,?,?,?)}");
            callableStatement.setInt(1, learnerId);
            callableStatement.setInt(2, courseId);
            callableStatement.setDouble(3, amountPaid);
            if (coupon == null) {
                callableStatement.setNull(4, Types.VARCHAR);
            } else {
                callableStatement.setString(4, coupon);
            }
            callableStatement.execute();
        } catch (SQLException e) {
            throw new InvalidInputException(e.getMessage());
        }
    }
}