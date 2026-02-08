package org.pushapp.provider.impl;

import org.pushapp.model.skill.Skill;
import org.pushapp.provider.SkillProvider;

import java.util.List;

public class SkillProviderImpl implements SkillProvider {

    private List<Skill> skills;

    @Override
    public List<Skill> getAvailableSkills() {
        return skills;
    }

    @Override
    public List<Skill> getAllSkills() {
        return skills;
    }
}
