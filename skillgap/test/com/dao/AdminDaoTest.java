package com.dao;

import com.dao.impl.AdminDaoImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AdminDaoTest {

    AdminDao adminDao = new AdminDaoImpl();

    // 24
    @Test
    public void fourEmployees() {
        Assertions.assertEquals(4, adminDao.getAllEmployees().size());
    }

    // 25
    @Test
    public void sevenCourses() {
        Assertions.assertEquals(7, adminDao.getAllCourses().size());
    }
}