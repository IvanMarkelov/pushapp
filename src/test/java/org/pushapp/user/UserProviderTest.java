package org.pushapp.user;

import org.pushapp.factory.EntityTestFactory;
import org.pushapp.model.entity.AppUser;
import org.pushapp.provider.UserProvider;
import org.junit.jupiter.api.Test;
import org.pushapp.provider.impl.UserProviderImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = UserProviderImpl.class))
public class UserProviderTest {

    @Autowired
    private UserProvider userProvider;

    @Test
    public void testGetAllUsers() {
        assertEquals(0L, userProvider.getAllUsers().size());
    }

    @Test
    public void testAddUser() {
        AppUser userA = EntityTestFactory.userA();
        userProvider.insert(userA);
        AppUser userB = EntityTestFactory.userB();
        userProvider.insert(userB);

        assertEquals(2L, userProvider.getAllUsers().size());
    }

    @Test
    public void testGetUserById() {
        AppUser userA = EntityTestFactory.userA();
        userProvider.insert(userA);
        List<AppUser> allUsers = userProvider.getAllUsers();
        AppUser appUser = allUsers.get(0);

        AppUser requestedUser = userProvider.getUserById(appUser.getUserId());
        assertEquals(userA, requestedUser);
    }

    @Test
    public void testDeleteUser() {
        AppUser userA = EntityTestFactory.userA();
        userProvider.insert(userA);
        AppUser userB = EntityTestFactory.userB();
        userProvider.insert(userB);

        assertEquals(2L, userProvider.getAllUsers().size());

        userProvider.delete(userB);

        assertEquals(1L, userProvider.getAllUsers().size());
    }

    @Test
    public void testUpdateUser() {
        AppUser userA = EntityTestFactory.userA();
        userProvider.insert(userA);

        List<AppUser> allUsers = userProvider.getAllUsers();
        AppUser userToUpdate = allUsers.get(0);
        userToUpdate.setName("Pavel");

        userProvider.update(userToUpdate);

        List<AppUser> allUsers2 = userProvider.getAllUsers();
        AppUser updatedUser = allUsers2.get(0);

        assertEquals("Pavel", updatedUser.getName());
    }

}
