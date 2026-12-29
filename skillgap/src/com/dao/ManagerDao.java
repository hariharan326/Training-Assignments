package com.dao;

import com.dto.TeamSkillDto;

import java.util.List;

public interface ManagerDao {
    List<TeamSkillDto> getTeamSkills(int userId);
    void assessSkill(int userId, int employeeSkillId, int level);
}