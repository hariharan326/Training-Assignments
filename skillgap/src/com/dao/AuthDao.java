package com.dao;

import com.dto.UserDto;

public interface AuthDao {
    UserDto login(String email, String password);
}