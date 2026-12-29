package com.dao.impl;

import com.dao.AdminDao;
import com.dto.CourseDto;
import com.dto.EmployeeDto;
import com.repository.AdminRepository;

import java.util.List;

public class AdminDaoImpl implements AdminDao {
    AdminRepository adminRepository = new AdminRepository();

    @Override
    public List<EmployeeDto> getAllEmployees() {
        return adminRepository.getAllEmployees();
    }

    @Override
    public List<CourseDto> getAllCourses() {
        return adminRepository.getAllCourses();
    }
}