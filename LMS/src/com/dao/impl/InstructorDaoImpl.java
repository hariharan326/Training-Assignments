package com.dao.impl;

import com.dao.InstructorDao;
import com.dto.CourseDto;
import com.dto.CourseLearnerStatDto;
import com.exception.InvalidInputException;
import com.repository.InstructorRepository;

import java.util.List;

public class InstructorDaoImpl implements InstructorDao {
    InstructorRepository instructorRepository = new InstructorRepository();

    @Override
    public int getInstructorId(String username) {
        int id = instructorRepository.getInstructorIdByUsername(username);
        if (id < 0) {
            throw new InvalidInputException("No instructor profile found for user " + username);
        }
        return id;
    }

    @Override
    public List<CourseDto> viewMyCourses(int instructorId) {
        return instructorRepository.getCoursesByInstructorId(instructorId);
    }

    @Override
    public List<CourseLearnerStatDto> viewLearnersPerCourse(int instructorId) {
        return instructorRepository.getCourseLearnerStats(instructorId);
    }
}