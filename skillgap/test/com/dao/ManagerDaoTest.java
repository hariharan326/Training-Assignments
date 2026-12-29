package com.dao;

import com.dao.impl.ManagerDaoImpl;
import com.exception.InvalidInputException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ManagerDaoTest {

    ManagerDao managerDao = new ManagerDaoImpl();

    // 19
    @Test
    public void teamMemberName() {
        Assertions.assertTrue(managerDao.getTeamSkills(2).stream()
                .anyMatch(x -> x.employeeName().equals("Divya Nair")));
    }

    // 20
    @Test
    public void teamMemberWrongSpelling() {
        Assertions.assertFalse(managerDao.getTeamSkills(2).stream()
                .anyMatch(x -> x.employeeName().equals("Divya Nayar")));
    }

    // 21
    @Test
    public void levelZero() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> managerDao.assessSkill(2, 1, 0));
    }

    // 22
    @Test
    public void levelSix() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> managerDao.assessSkill(2, 1, 6));
    }

    // 23
    @Test
    public void otherTeamSkill() {
        Assertions.assertThrows(InvalidInputException.class,
                () -> managerDao.assessSkill(2, 9, 3));
    }
}