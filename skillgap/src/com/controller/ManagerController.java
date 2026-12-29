package com.controller;

import com.dao.ManagerDao;
import com.dao.impl.ManagerDaoImpl;
import com.exception.InvalidInputException;

import java.util.Scanner;

public class ManagerController {
    ManagerDao managerDao = new ManagerDaoImpl();

    public void process(Scanner sc, int userId) {
        while (true) {
            System.out.println("--------- Manager Menu ---------");
            System.out.println("1. View my team skills");
            System.out.println("2. Assess a skill");
            System.out.println("0. Logout");
            String choice = sc.nextLine();

            if (choice.equals("0")) {
                break;
            }
            switch (choice) {
                case "1" -> managerDao.getTeamSkills(userId).forEach(System.out::println);
                case "2" -> assess(sc, userId);
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void assess(Scanner sc, int userId) {
        managerDao.getTeamSkills(userId).forEach(System.out::println);
        try {
            System.out.println("Enter employee skill id: ");
            int employeeSkillId = Integer.parseInt(sc.nextLine());
            System.out.println("Enter new level (1-5): ");
            int level = Integer.parseInt(sc.nextLine());
            managerDao.assessSkill(userId, employeeSkillId, level);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number");
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        }
    }
}