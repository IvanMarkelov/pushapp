package org.pushapp.provider;


import org.pushapp.model.entity.Skill;

import java.util.List;

public interface SkillProvider {

//    List<Skill> getAvailableSkills();
    List<Skill> getAllSkills();
    void insert(Skill skill);
    Skill getSkillById(Long skillId);
    void delete(Skill skill);
    void update(Skill skill);
}
