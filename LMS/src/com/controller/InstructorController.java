package com.controller;

import com.dao.InstructorDao;
import com.dao.impl.InstructorDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseLearnerStatDto;
import com.exception.InvalidInputException;

import java.util.List;
import java.util.Scanner;

public class InstructorController {
    Scanner sc = new Scanner(System.in);
    InstructorDao instructorDao = new InstructorDaoImpl();

    public void process(String username) {
        int instructorId;
        try {
            instructorId = instructorDao.getInstructorId(username);
        } catch (InvalidInputException e) {
            IO.println(e.getMessage());
            return;
        }

        while(true){
            IO.println("--------------Instructor Dashboard-----------");
            IO.println("1 to view my courses");
            IO.println("2 to view number of learners enrolled in each of my courses");
            IO.println("0 to Exit");
            IO.println("---------------------------------------------");
            int input = sc.nextInt();
            if(input == 0) break;

            switch(input){
                case 1->{
                    List<CourseDto> list = instructorDao.viewMyCourses(instructorId);
                    if(list.isEmpty()){
                        IO.println("You are not teaching any course yet");
                    }
                    else{
                        list.forEach(System.out :: println);
                    }
                }
                case 2->{
                    List<CourseLearnerStatDto> list = instructorDao.viewLearnersPerCourse(instructorId);
                    if(list.isEmpty()){
                        IO.println("You are not teaching any course yet");
                    }
                    else{
                        list.forEach(System.out :: println);
                    }
                }
                default->{IO.println("Invalid input");}
            }
        }
    }
}