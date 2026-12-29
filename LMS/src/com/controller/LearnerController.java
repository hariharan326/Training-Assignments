package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;
import com.exception.InvalidInputException;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {
    Scanner sc = new Scanner(System.in);
    LearnerDao learnerDao = new LearnerDaoImpl();

    public void process(String username) {
        int learnerId;
        try {
            learnerId = learnerDao.getLearnerId(username);
        } catch (InvalidInputException e) {
            IO.println(e.getMessage());
            return;
        }

        while(true){
            IO.println("--------------Learner Dashboard-----------");
            IO.println("1 to see all enrolled courses");
            IO.println("2 to enroll in a course");
            IO.println("3. View Courses by Instructor");
            IO.println("4. View Courses & Instructor Stat");
            IO.println("0. Exit");
            IO.println("------------------------------------------");
            int input = sc.nextInt();
            if(input == 0) break;

            switch(input){
                case 1->{
                    List<EnrolledCourseDto> list = learnerDao.viewEnrolledCourses(learnerId);
                    if(list.isEmpty()){
                        IO.println("You have not enrolled in any course yet");
                    }
                    else{
                        list.forEach(System.out :: println);
                    }
                }
                case 2->{
                    enrollInCourse(learnerId);
                }

                case 3->{
                    Map<String, List<CourseDto>> map = learnerDao.viewCoursesByInstructorV1();
                    for(String key :map.keySet()){
                        IO.println("Instructor: " + key.toUpperCase());
                        List<CourseDto> list = map.get(key);
                        IO.println("--courses taught by instructor " + key);
                        list.forEach(System.out :: println);
                    }
                }
                case 4->{
                    List<CourseInstructorStatDto> listDto = learnerDao.viewCoursesByInstructorV2();
                    listDto.forEach(System.out :: println);
                }
                default->{IO.println("Invalid input");}
            }
        }
    }

    private void enrollInCourse(int learnerId) {
        List<CourseDto> available = learnerDao.viewCoursesAvailableToEnroll(learnerId);
        if(available.isEmpty()){
            IO.println("No courses available, you are already enrolled in all of them");
            return;
        }
        IO.println("--------Courses you can enroll in--------");
        available.forEach(System.out :: println);

        try {
            IO.println("Enter course id: ");
            int courseId = sc.nextInt();
            IO.println("Enter amount paid: ");
            double amountPaid = sc.nextDouble();
            IO.println("Enter coupon (or 'none'): ");
            String coupon = sc.next();
            if(coupon.equalsIgnoreCase("none")){
                coupon = null;
            }

            learnerDao.enroll(learnerId, courseId, amountPaid, coupon);
            IO.println("Enrolled successfully");
        }
        catch(InputMismatchException e){
            sc.nextLine();
            IO.println("Invalid input, please enter numbers for course id and amount");
        }
        catch(InvalidInputException e){
            IO.println(e.getMessage());
        }
    }
}