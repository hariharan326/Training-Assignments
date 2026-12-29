package com.main;

import com.controller.AdminController;
import com.controller.EmployeeController;
import com.controller.ManagerController;
import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.dto.UserDto;
import com.exception.InvalidInputException;

import java.util.Scanner;

public class SkillGapApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthDao authDao = new AuthDaoImpl();

        while (true) {
            System.out.println("--------- Skill Gap Platform ---------");
            System.out.println("1. Login");
            System.out.println("0. Exit");
            String choice = sc.nextLine();

            if (choice.equals("0")) {
                break;
            }
            if (!choice.equals("1")) {
                System.out.println("Invalid choice");
                continue;
            }

            System.out.println("Email: ");
            String email = sc.nextLine();
            System.out.println("Password: ");
            String password = sc.nextLine();

            try {
                UserDto user = authDao.login(email, password);
                System.out.println("Welcome " + user.name());

                switch (user.role()) {
                    case ADMIN -> new AdminController().process(sc);
                    case MANAGER -> new ManagerController().process(sc, user.id());
                    case EMPLOYEE -> new EmployeeController().process(sc, user.id());
                }
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }
}