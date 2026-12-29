package com.dao;

import com.dto.CourseDto;
import com.dto.EmployeeDto;

import java.util.List;

public interface AdminDao {
    List<EmployeeDto> getAllEmployees();
    List<CourseDto> getAllCourses();
}