package com.repository;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.enums.Role;
import com.exception.InvalidInputException;
import com.model.Address;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    public List<CourseDto> getCourseInfo() {
        List<CourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()){
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                    """;

            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()){
                CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getDouble("fee"),
                        rst.getString("instructor_name"),
                        rst.getString("department_name")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
        }
        return list;
    }

    public List<LearnerDto> getLearnerInfo() {
        List<LearnerDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()){
            String sql= """
                    select l.id as id,
                    l.name as name,
                    u.username as username,
                    c.main_email as email,
                    coalesce(a.city , 'Not Provided') as city
                    from learner l
                    LEFT JOIN user u ON l.user_id = u.id
                    LEFT JOIN contact c ON l.contact_id = c.id
                    LEFT JOIN address a ON l.address_id = a.id;
                    """;
            PreparedStatement stmt = con.prepareCall(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
                LearnerDto dto = new LearnerDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            e.printStackTrace();

        }
        return list;
    }

    public List<InstructorDto> getInstructorInfo() {
        List<InstructorDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()){
            String sql = """
                    select i.id as id,
                    i.name as name,
                    i.salary as salary,
                    u.username as username,
                    c.main_email as email,
                    coalesce(a.city, 'Not Provided') as city,
                    coalesce(l.name, 'No Lead') as lead_name
                    from instructor i
                    JOIN user u ON i.user_id = u.id
                    JOIN contact c ON i.contact_id = c.id
                    LEFT JOIN address a ON i.address_id = a.id
                    LEFT JOIN instructor l ON l.id = i.lead_id
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()){
                InstructorDto dto = new InstructorDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getDouble("salary"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city"),
                        rst.getString("lead_name")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
        }
        return list;
    }

    public void addInstructor(Instructor instructor) {
        try (Connection con = DBConnection.dbConnect()) {
            con.setAutoCommit(false);
            try {
                User user = instructor.getUser();
                Contact contact = instructor.getContact();
                Address address = instructor.getAddress();

                PreparedStatement check = con.prepareStatement("select 1 from user where username = ?");
                check.setString(1, user.getUsername());
                if (check.executeQuery().next()) {
                    throw new InvalidInputException("Username already taken, try a new one");
                }

                long userId = insertAndGetId(con,
                        "insert into user(username, password, role, is_active) values (?, ?, ?, ?)",
                        user.getUsername(), user.getPassword(), Role.INSTRUCTOR.toString(), true);

                long contactId = insertAndGetId(con,
                        "insert into contact(primary_contact, main_email) values (?, ?)",
                        contact.getPrimaryContact(), contact.getPrimaryEmail());

                long addressId = insertAndGetId(con,
                        "insert into address(city, pincode) values (?, ?)",
                        address.getCity(), address.getPincode());

                insertAndGetId(con,
                        "insert into instructor(name, salary, contact_id, user_id, address_id) values (?, ?, ?, ?, ?)",
                        instructor.getName(), instructor.getSalary(), contactId, userId, addressId);

                con.commit();
            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new InvalidInputException("Could not onboard instructor: " + e.getMessage());
        }
    }

    private long insertAndGetId(Connection con, String sql, Object... params) throws SQLException {
        PreparedStatement pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
        for (int i = 0; i < params.length; i++) {
            pstmt.setObject(i + 1, params[i]);
        }
        pstmt.executeUpdate();
        ResultSet rst = pstmt.getGeneratedKeys();
        rst.next();
        return rst.getLong(1);
    }

    public List<CourseInstructorStatDto> getCourseInstructorStat()  {
        List<CourseInstructorStatDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select i.name, count(c.id) as num_of_courses
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    group by i.name
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
                CourseInstructorStatDto dto = new CourseInstructorStatDto(
                        rst.getString("name"),
                        rst.getInt("num_of_courses")
                );
                list.add(dto);
            }

        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        return list;
    }
}