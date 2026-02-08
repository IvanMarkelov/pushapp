package org.pushapp.model.user;

import lombok.Getter;

@Getter
public class User extends AbstractUser {

    private String userId;
    private String name;
    private String email;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        User user = (User) o;

        return userId.equals(user.userId);
    }

    @Override
    public int hashCode() {
        return userId.hashCode();
    }
}
