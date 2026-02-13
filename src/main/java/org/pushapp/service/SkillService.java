package org.pushapp.service;

import org.pushapp.model.dto.SkillDto;

import java.util.List;

public interface SkillService {
    List<SkillDto> findAllSkills();

    void addSkill(SkillDto skill);

    SkillDto findSkillById(Long id);

    void removeSkill(Long id);

    void updateSkill(SkillDto skill);
}
