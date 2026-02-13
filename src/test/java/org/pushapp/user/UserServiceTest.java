package org.pushapp.user;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.pushapp.model.dto.UserDto;
import org.pushapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
public class UserServiceTest {

    @Autowired
    UserService userService;
    @Autowired
    EntityManager entityManager;

    @Test
    public void testFindAllUsers() {
        assertEquals(0L, userService.findAllUsers().size());
    }

    @Test
    @Rollback
    public void testAddUser() {
        UserDto userA = new UserDto("Mark");
        userService.addUser(userA);
        UserDto userB = new UserDto("Pavel");
        userService.addUser(userB);

        assertEquals(2L, userService.findAllUsers().size());
    }

    @Test
    @Rollback
    public void testFindUserById() {
        UserDto user = new UserDto("Mark");
        userService.addUser(user);
        List<UserDto> allUsers = userService.findAllUsers();
        Long id = allUsers.get(0).getId();

        assertEquals("Mark", userService.findUserById(id).getName());
    }

    @Test
    public void testRemoveUser() {
        UserDto user = new UserDto("Mark");
        userService.addUser(user);
        List<UserDto> allUsers = userService.findAllUsers();
        assertEquals(1L, allUsers.size());
        UserDto userToDelete = allUsers.get(0);

        userService.removeUser(userToDelete.getId());

        assertEquals(0L, userService.findAllUsers().size());
    }

    @Test
    @Rollback
    public void testUpdateUser() {
        UserDto user = new UserDto("Mark");
        userService.addUser(user);
        UserDto userToUpdate = userService.findAllUsers().get(0);
        userToUpdate.setName("Pavel");
        Long userId = userToUpdate.getId();

        userService.updateUser(userToUpdate);

        assertEquals("Pavel", userService.findUserById(userId).getName());
    }
}
