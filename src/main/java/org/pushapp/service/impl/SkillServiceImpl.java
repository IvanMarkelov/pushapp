package org.pushapp.service.impl;

import org.pushapp.mapper.SkillMapper;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.entity.Skill;
import org.pushapp.provider.SkillProvider;
import org.pushapp.service.SkillService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SkillServiceImpl implements SkillService {

    private final SkillProvider skillProvider;
    private final SkillMapper mapper;

    public SkillServiceImpl(SkillProvider skillProvider, SkillMapper mapper) {
        this.skillProvider = skillProvider;
        this.mapper = mapper;
    }

    @Override
    public List<SkillDto> findAllSkills() {
        List<Skill> allSkills = skillProvider.getAllSkills();
        return allSkills.stream().map(mapper::mapEntityToSkillDto).toList();
    }

    @Override
    public void addSkill(SkillDto skillDto) {
        Skill skill = mapper.mapSkillDtoToEntity(skillDto);
        skillProvider.insert(skill);
    }

    @Override
    public SkillDto findSkillById(Long id) {
        Skill skill = skillProvider.getSkillById(id);
        return mapper.mapEntityToSkillDto(skill);
    }

    @Override
    public void removeSkill(Long id) {
        Skill skill = skillProvider.getSkillById(id);
        skillProvider.delete(skill);
    }

    @Override
    public void updateSkill(SkillDto skill) {
        skillProvider.update(mapper.mapSkillDtoToEntity(skill));
    }
}
