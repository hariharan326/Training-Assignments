package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;
import com.exception.InvalidInputException;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDao {
    AdminRepository adminRepository = new AdminRepository();
    LearnerRepository learnerRepository = new LearnerRepository();

    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        List<CourseDto> listCourses = adminRepository.getCourseInfo();

        return listCourses.stream()
                .collect(Collectors.groupingBy(CourseDto::instructorName));
    }

    @Override
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() {
        List<CourseInstructorStatDto> list =  adminRepository.getCourseInstructorStat();
        return list;
    }

    @Override
    public int getLearnerId(String username) {
        int id = learnerRepository.getLearnerIdByUsername(username);
        if (id < 0) {
            throw new InvalidInputException("No learner profile found for user " + username);
        }
        return id;
    }

    @Override
    public List<EnrolledCourseDto> viewEnrolledCourses(int learnerId) {
        return learnerRepository.getEnrolledCourses(learnerId);
    }

    @Override
    public List<CourseDto> viewCoursesAvailableToEnroll(int learnerId) {
        Set<Integer> enrolledIds = learnerRepository.getEnrolledCourses(learnerId).stream()
                .map(EnrolledCourseDto::courseId)
                .collect(Collectors.toSet());

        return adminRepository.getCourseInfo().stream()
                .filter(c -> !enrolledIds.contains(c.courseId()))
                .toList();
    }

    @Override
    public void enroll(int learnerId, int courseId, double amountPaid, String coupon) {
        if (amountPaid < 0) {
            throw new InvalidInputException("Amount paid cannot be negative");
        }

        CourseDto course = adminRepository.getCourseInfo().stream()
                .filter(c -> c.courseId() == courseId)
                .findFirst()
                .orElseThrow(() -> new InvalidInputException("Course id invalid"));

        if (amountPaid > course.fee()) {
            throw new InvalidInputException("Amount paid cannot be more than the course fee (" + course.fee() + ")");
        }

        learnerRepository.enroll(learnerId, courseId, amountPaid, coupon);
    }
}