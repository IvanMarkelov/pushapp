package org.pushapp.provider.mock;

import org.pushapp.model.skill.Skill;
import org.pushapp.provider.SkillProvider;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class SkillProviderMock implements SkillProvider {

    private final List<Skill> skills = new ArrayList<>();

    public SkillProviderMock() {
        skills.add(new Skill("1", "Push-ups"));
        skills.add(new Skill("2", "Dips"));
    }

    @Override
    public List<Skill> getAvailableSkills() {
        return skills;
    }

    @Override
    public List<Skill> getAllSkills() {
        return skills;
    }
}
