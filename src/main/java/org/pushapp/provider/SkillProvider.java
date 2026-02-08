package org.pushapp.provider;

import org.pushapp.model.skill.Skill;

import java.util.List;

public interface SkillProvider {

    List<Skill> getAvailableSkills();
    List<Skill> getAllSkills();
}
