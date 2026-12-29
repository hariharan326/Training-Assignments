package com.dao.impl;

import com.dao.AuthDao;
import com.dto.UserDto;
import com.exception.InvalidInputException;
import com.repository.AuthRepository;

public class AuthDaoImpl implements AuthDao {
    AuthRepository authRepository = new AuthRepository();

    @Override
    public UserDto login(String email, String password) {
        UserDto user = authRepository.login(email, password);
        if (user == null) {
            throw new InvalidInputException("Invalid email or password");
        }
        return user;
    }
}