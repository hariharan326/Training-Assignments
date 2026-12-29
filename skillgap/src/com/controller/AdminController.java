package com.controller;

import com.dao.AdminDao;
import com.dao.impl.AdminDaoImpl;

import java.util.Scanner;

public class AdminController {
    AdminDao adminDao = new AdminDaoImpl();

    public void process(Scanner sc) {
        while (true) {
            System.out.println("--------- Admin Menu ---------");
            System.out.println("1. View all employees");
            System.out.println("2. View all courses");
            System.out.println("0. Logout");
            String choice = sc.nextLine();

            if (choice.equals("0")) {
                break;
            }
            switch (choice) {
                case "1" -> adminDao.getAllEmployees().forEach(System.out::println);
                case "2" -> adminDao.getAllCourses().forEach(System.out::println);
                default -> System.out.println("Invalid choice");
            }
        }
    }
}