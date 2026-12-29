package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;

import java.util.List;
import java.util.Map;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();
    List<CourseInstructorStatDto> viewCoursesByInstructorV2();

    int getLearnerId(String username);
    List<EnrolledCourseDto> viewEnrolledCourses(int learnerId);
    List<CourseDto> viewCoursesAvailableToEnroll(int learnerId);
    void enroll(int learnerId, int courseId, double amountPaid, String coupon);
}