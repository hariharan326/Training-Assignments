package com.controller;

import com.dao.EmployeeDao;
import com.dao.impl.EmployeeDaoImpl;
import com.dto.CourseDto;
import com.exception.InvalidInputException;

import java.util.List;
import java.util.Scanner;

public class EmployeeController {
    EmployeeDao employeeDao = new EmployeeDaoImpl();

    public void process(Scanner sc, int userId) {
        while (true) {
            System.out.println("--------- Employee Menu ---------");
            System.out.println("1. View my skills");
            System.out.println("2. View recommended courses");
            System.out.println("3. Enroll in a course");
            System.out.println("4. View my enrollments");
            System.out.println("0. Logout");
            String choice = sc.nextLine();

            if (choice.equals("0")) {
                break;
            }
            switch (choice) {
                case "1" -> employeeDao.getSkills(userId).forEach(System.out::println);
                case "2" -> showRecommended(userId);
                case "3" -> enroll(sc, userId);
                case "4" -> employeeDao.getEnrollments(userId).forEach(System.out::println);
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void showRecommended(int userId) {
        List<CourseDto> list = employeeDao.getRecommendedCourses(userId);
        if (list.isEmpty()) {
            System.out.println("No courses to recommend");
        } else {
            list.forEach(System.out::println);
        }
    }

    private void enroll(Scanner sc, int userId) {
        showRecommended(userId);
        System.out.println("Enter course id: ");
        try {
            int courseId = Integer.parseInt(sc.nextLine());
            employeeDao.enroll(userId, courseId);
            System.out.println("Enrolled successfully");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number");
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }
}