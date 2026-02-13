package org.pushapp.controller;


import org.pushapp.model.dto.UserDto;
import org.pushapp.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/mock/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(value = "/findAll")
    public List<UserDto> findAll() {
        return userService.findAllUsers();
    }

    @GetMapping(value = "/findById/{userId}")
    public UserDto findById(@PathVariable("userId") Long userId) {
        return userService.findUserById(userId);
    }

    @PostMapping(value = "/create")
    public void create(@RequestBody UserDto user) {
        userService.addUser(user);
    }

    @PostMapping(value = "/edit")
    public void edit(@RequestBody UserDto user) {
        userService.updateUser(user);
    }

    @PostMapping(value = "/remove/{userId}")
    public void remove(@PathVariable("userId") Long userId) {
        userService.removeUser(userId);
    }
}
