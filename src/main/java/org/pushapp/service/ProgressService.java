package org.pushapp.service;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.dto.UserDto;
import org.pushapp.model.training.UserExerciseProgress;
import org.pushapp.model.evaluation.EvaluationResult;
import org.pushapp.model.training.TrainingResult;

import java.util.List;

public interface ProgressService {

    void addNewSkillsToProgress(UserDto user, List<ExerciseDto> beginnerExercises);
    void updateProgress(UserDto userDto, TrainingResult result);
    void addEvaluationResults(UserDto user, EvaluationResult result);
    UserExerciseProgress getProgressForSkills(UserDto userDto, List<SkillDto> skills);
    UserExerciseProgress getProgressOnActiveExercises(UserDto user, List<SkillDto> skills);
}
