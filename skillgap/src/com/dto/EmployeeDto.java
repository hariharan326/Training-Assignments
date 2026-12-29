package com.dto;

public record EmployeeDto(int id, String name, String designation,
                          String department, String managerName) {
}