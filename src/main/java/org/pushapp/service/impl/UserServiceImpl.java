package org.pushapp.service.impl;

import org.pushapp.mapper.UserMapper;
import org.pushapp.model.dto.UserDto;
import org.pushapp.model.entity.AppUser;
import org.pushapp.provider.UserProvider;
import org.pushapp.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserProvider userProvider;
    private final UserMapper mapper;

    public UserServiceImpl(UserProvider userProvider,
                           UserMapper mapper) {
        this.userProvider = userProvider;
        this.mapper = mapper;
    }

    @Override
    public List<UserDto> findAllUsers() {
        List<AppUser> allUsers = userProvider.getAllUsers();
        return allUsers.stream().map(mapper::mapEntityToUserDto).toList();
    }

    @Override
    public void addUser(UserDto user) {
        userProvider.insert(mapper.mapDtoToEntity(user));
    }

    @Override
    public void removeUser(Long id) {
        AppUser userToDelete = userProvider.getUserById(id);
        userProvider.delete(userToDelete);
    }

    @Override
    public void updateUser(UserDto user) {
        userProvider.update(mapper.mapDtoToEntity(user));
    }

    @Override
    public UserDto findUserById(Long id) {
        return mapper.mapEntityToUserDto(userProvider.getUserById(id));
    }
}
