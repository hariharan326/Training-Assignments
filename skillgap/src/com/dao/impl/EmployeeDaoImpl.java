package com.dao.impl;

import com.dao.EmployeeDao;
import com.dto.CourseDto;
import com.dto.EnrollmentDto;
import com.dto.SkillDto;
import com.exception.InvalidInputException;
import com.repository.EmployeeRepository;

import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {
    EmployeeRepository employeeRepository = new EmployeeRepository();

    @Override
    public List<SkillDto> getSkills(int userId) {
        return employeeRepository.getSkills(userId);
    }

    @Override
    public List<CourseDto> getRecommendedCourses(int userId) {
        return employeeRepository.getRecommendedCourses(userId);
    }

    @Override
    public void enroll(int userId, int courseId) {
        // only a recommended course can be chosen
        boolean found = false;
        for (CourseDto course : getRecommendedCourses(userId)) {
            if (course.id() == courseId) {
                found = true;
            }
        }
        if (!found) {
            throw new InvalidInputException("Pick a course id from the recommended list");
        }
        employeeRepository.enroll(userId, courseId);
    }

    @Override
    public List<EnrollmentDto> getEnrollments(int userId) {
        return employeeRepository.getEnrollments(userId);
    }
}