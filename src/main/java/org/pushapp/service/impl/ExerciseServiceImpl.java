package org.pushapp.service.impl;

import org.pushapp.mapper.SkillMapper;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.entity.Exercise;
import org.pushapp.model.entity.Skill;
import org.pushapp.provider.ExerciseProvider;
import org.pushapp.provider.SkillProvider;
import org.pushapp.service.ExerciseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional
public class ExerciseServiceImpl implements ExerciseService {

    private final ExerciseProvider exerciseProvider;
    private final SkillProvider skillProvider;
    private final SkillMapper skillMapper;

    public ExerciseServiceImpl(ExerciseProvider exerciseProvider,
                               SkillProvider skillProvider,
                               SkillMapper skillMapper) {
        this.exerciseProvider = exerciseProvider;
        this.skillProvider = skillProvider;
        this.skillMapper = skillMapper;
    }

    public ExerciseDto getBeginnerExercise(SkillDto skillDto) {
        Skill skill = skillProvider.getSkillById(skillDto.getId());
        Exercise exercise = exerciseProvider.getLowestDifficultyExerciseForSkill(skill);
        return skillMapper.mapEntityToExerciseDto(exercise);
    }

    public List<ExerciseDto> getExerciseProgression(SkillDto skillDto) {
        return skillProvider.getSkillById(skillDto.getId()).getExercises()
                .stream()
                .map(skillMapper::mapEntityToExerciseDto)
                .sorted(Comparator.comparingInt(ExerciseDto::getDifficultyOrder))
                .toList();
    }

    public ExerciseDto getNextExerciseInProgression(ExerciseDto exerciseDto) {
        Exercise exercise = exerciseProvider.getHigherDifficultyExercises(skillMapper.mapExerciseDtoToEntity(exerciseDto));
        return skillMapper.mapEntityToExerciseDto(exercise);
    }

    @Override
    public ExerciseDto getExerciseById(Long id) {
        Exercise exercise = exerciseProvider.getExerciseById(id);
        return skillMapper.mapEntityToExerciseDto(exercise);
    }
}