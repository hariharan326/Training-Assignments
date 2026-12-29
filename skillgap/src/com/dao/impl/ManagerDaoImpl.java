package com.dao.impl;

import com.dao.ManagerDao;
import com.dto.TeamSkillDto;
import com.exception.InvalidInputException;
import com.repository.ManagerRepository;

import java.util.List;

public class ManagerDaoImpl implements ManagerDao {
    ManagerRepository managerRepository = new ManagerRepository();

    @Override
    public List<TeamSkillDto> getTeamSkills(int userId) {
        return managerRepository.getTeamSkills(userId);
    }

    @Override
    public void assessSkill(int userId, int employeeSkillId, int level) {
        if (level < 1 || level > 5) {
            throw new InvalidInputException("Level must be between 1 and 5");
        }

        // a manager can assess only their own team
        boolean found = false;
        for (TeamSkillDto skill : getTeamSkills(userId)) {
            if (skill.employeeSkillId() == employeeSkillId) {
                found = true;
            }
        }
        if (!found) {
            throw new InvalidInputException("This id is not in your team");
        }
        managerRepository.assessSkill(userId, employeeSkillId, level);
    }
}