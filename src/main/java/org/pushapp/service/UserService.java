package org.pushapp.service;

import org.pushapp.model.dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> findAllUsers();
    void addUser(UserDto user);
    void removeUser(Long id);
    void updateUser(UserDto user);
    UserDto findUserById(Long id);
}
