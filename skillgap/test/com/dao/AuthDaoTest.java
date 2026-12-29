package com.dao;

import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidInputException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AuthDaoTest {

    AuthDao authDao = new AuthDaoImpl();

    // 1
    @Test
    public void correctLogin() {
        Assertions.assertEquals("Arun Patel", authDao.login("arun@skillgap.com", "arun@123").name());
    }

    // 2
    @Test
    public void employeeRole() {
        Assertions.assertEquals(Role.EMPLOYEE, authDao.login("arun@skillgap.com", "arun@123").role());
    }

    // 3
    @Test
    public void managerRole() {
        Assertions.assertEquals(Role.MANAGER, authDao.login("ravi@skillgap.com", "ravi@123").role());
    }

    // 4
    @Test
    public void adminRole() {
        Assertions.assertEquals(Role.ADMIN, authDao.login("admin@skillgap.com", "admin@123").role());
    }

    // 5
    @Test
    public void wrongSpellingInName() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> authDao.login("arunn@skillgap.com", "arun@123"));
    }

    // 6
    @Test
    public void wrongSpellingInDomain() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> authDao.login("arun@skilgap.com", "arun@123"));
    }

    // 7
    @Test
    public void missingDotCom() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> authDao.login("arun@skillgap", "arun@123"));
    }

    // 8
    @Test
    public void wrongPassword() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> authDao.login("arun@skillgap.com", "arun@124"));
    }

    // 9
    @Test
    public void emptyFields() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> authDao.login("", ""));
    }

    // 10
    @Test
    public void inactiveUser() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> authDao.login("meena@skillgap.com", "meena@123"));
    }
}