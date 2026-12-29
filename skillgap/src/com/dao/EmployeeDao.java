package com.dao;

import com.dto.CourseDto;
import com.dto.EnrollmentDto;
import com.dto.SkillDto;

import java.util.List;

public interface EmployeeDao {
    List<SkillDto> getSkills(int userId);
    List<CourseDto> getRecommendedCourses(int userId);
    void enroll(int userId, int courseId);
    List<EnrollmentDto> getEnrollments(int userId);
}