package org.pushapp.provider;

import org.pushapp.model.entity.AppUser;

import java.util.List;

public interface UserProvider {
    List<AppUser> getAllUsers();

    void insert(AppUser user);

    AppUser getUserById(Long id);

    void delete(AppUser user);

    void update(AppUser user);
}
