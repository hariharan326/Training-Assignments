package com.dao;

import com.dto.CourseDto;
import com.dto.CourseLearnerStatDto;

import java.util.List;

public interface InstructorDao {
    int getInstructorId(String username);
    List<CourseDto> viewMyCourses(int instructorId);
    List<CourseLearnerStatDto> viewLearnersPerCourse(int instructorId);
}