package com.dto;

public record TeamSkillDto(int employeeSkillId, String employeeName,
                           String skillName, int level, String lastAssessed) {
}