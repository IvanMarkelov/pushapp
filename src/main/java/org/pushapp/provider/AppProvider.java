package org.pushapp.provider;

import org.pushapp.model.Skill;
import org.pushapp.model.user.User;

public interface AppProvider {

    Skill getSkill(long skillId);
    User getUser(long userId);

    void addSkill(Skill skill);
    void addUser(User user);
}
