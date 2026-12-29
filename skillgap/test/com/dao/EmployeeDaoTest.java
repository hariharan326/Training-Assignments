package com.dao;

import com.dao.impl.EmployeeDaoImpl;
import com.exception.InvalidInputException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class EmployeeDaoTest {

    EmployeeDao employeeDao = new EmployeeDaoImpl();

    // 11
    @Test
    public void threeSkills() {
        Assertions.assertEquals(3, employeeDao.getSkills(4).size());
    }

    // 12
    @Test
    public void skillNameCorrect() {
        Assertions.assertTrue(employeeDao.getSkills(4).stream()
                .anyMatch(x -> x.skillName().equals("Java")));
    }

    // 13
    @Test
    public void skillNameWrongSpelling() {
        Assertions.assertFalse(employeeDao.getSkills(4).stream()
                .anyMatch(x -> x.skillName().equals("Jaav")));
    }

    // 14
    @Test
    public void twoWordSkillName() {
        Assertions.assertTrue(employeeDao.getSkills(4).stream()
                .anyMatch(x -> x.skillName().equals("Spring Boot")));
    }

    // 15
    @Test
    public void unknownUserHasNoSkills() {
        Assertions.assertTrue(employeeDao.getSkills(99).isEmpty());
    }

    // 16
    @Test
    public void courseTitleCorrect() {
        Assertions.assertTrue(employeeDao.getEnrollments(4).stream()
                .anyMatch(x -> x.courseTitle().equals("Spring Boot Microservices")));
    }

    // 17
    @Test
    public void enrollWrongCourseId() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> employeeDao.enroll(4, 99));
    }

    // 18
    @Test
    public void enrollSameCourseAgain() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> employeeDao.enroll(4, 3));
    }
}