package org.pushapp.service;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.SkillDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ExerciseService {

    ExerciseDto getBeginnerExercise(SkillDto skill);
    List<ExerciseDto> getExerciseProgression(SkillDto skill);
    ExerciseDto getNextExerciseInProgression(ExerciseDto exercise);
    ExerciseDto getExerciseById(Long id);
}