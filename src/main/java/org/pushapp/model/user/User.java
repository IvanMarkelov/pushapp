package org.pushapp.model.user;

import lombok.Getter;

@Getter
public class User extends AbstractUser {

    private long userId;
    private String name;
    private String email;
    private Profile profile;

    public User(long userId, String name) {
        this.userId = userId;
        this.name = name;
    }
}
