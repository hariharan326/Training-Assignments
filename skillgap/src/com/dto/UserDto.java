package com.dto;

import com.enums.Role;

public record UserDto(int id, String name, Role role) {
}