package org.pushapp.mapper;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.PhysicalExerciseDto;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.entity.Exercise;
import org.pushapp.model.entity.PhysicalExercise;
import org.pushapp.model.entity.Skill;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SkillMapper {

    public SkillDto mapEntityToSkillDto(Skill entity) {
        SkillDto skillDto = new SkillDto(entity.getName());
        skillDto.setId(entity.getSkillId());
        List<ExerciseDto> exercises = new ArrayList<>(entity.getExercises().size());
        for (Exercise ex : entity.getExercises()) {
            ExerciseDto exDto = mapEntityToExerciseDto(ex);
            exercises.add(exDto);
        }
        skillDto.setExercises(exercises);
        return skillDto;
    }

    public Skill mapSkillDtoToEntity(SkillDto dto) {
        Skill skill = new Skill();
        skill.setName(dto.getName());
        if (dto.getId() != null) skill.setSkillId(dto.getId());
        for (ExerciseDto exDto : dto.getExercises()) {
            skill.addExercise(mapExerciseDtoToEntity(exDto));
        }
        return skill;
    }

    public ExerciseDto mapEntityToExerciseDto(Exercise entity) {
        ExerciseDto dto = new PhysicalExerciseDto();
        dto.setExerciseId(String.valueOf(entity.getExerciseId()));
        dto.setProgressionType(entity.getProgressionType());
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        dto.setSetsAmount(entity.getSetsAmount());
        dto.setRequirementType(entity.getRequirementType());
        dto.setMinimalValue(entity.getMinimalValue());
        dto.setRequiredValue(entity.getRequiredValue());
        dto.setDifficultyOrder(entity.getDifficultyOrder());
        return dto;
    }

    public Exercise mapExerciseDtoToEntity(ExerciseDto dto) {
        Exercise exercise = new PhysicalExercise();
        if (dto.getExerciseId() != null) exercise.setExerciseId(Long.valueOf(dto.getExerciseId()));
        exercise.setProgressionType(dto.getProgressionType());
        exercise.setTitle(dto.getTitle());
        exercise.setDescription(dto.getDescription());
        exercise.setSetsAmount(dto.getSetsAmount());
        exercise.setRequirementType(dto.getRequirementType());
        exercise.setMinimalValue(dto.getMinimalValue());
        exercise.setRequiredValue(dto.getRequiredValue());
        exercise.setDifficultyOrder(dto.getDifficultyOrder());
        return exercise;
    }
}
