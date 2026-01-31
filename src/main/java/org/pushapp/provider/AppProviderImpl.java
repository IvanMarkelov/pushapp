package org.pushapp.provider;

import org.pushapp.model.Exercise;
import org.pushapp.model.Skill;
import org.pushapp.model.user.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AppProviderImpl implements AppProvider {

    private final Map<Long, Skill> skillBase;
    private final Map<Long, Exercise> exerciseBase;
    private final Map<Skill, List<Exercise>> skillExerciseBase;
    private final Map<Long, User> userBase;

    public AppProviderImpl() {
        this.skillExerciseBase = new HashMap<>();
        skillBase = new HashMap<>();
        exerciseBase = new HashMap<>();
        userBase = new HashMap<>();
    }

    @Override
    public Skill getSkill(long skillId) {
        return skillBase.get(skillId);
    }

    @Override
    public User getUser(long userId) {
        return userBase.get(userId);
    }

    @Override
    public void addSkill(Skill skill) {
        skillBase.put(skill.getSkillId(), skill);
    }

    @Override
    public void addUser(User user) {
        userBase.put(user.getUserId(), user);
    }
}
