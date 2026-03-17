package org.pushapp.service;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.dto.TrainingType;
import org.pushapp.model.dto.UserDto;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.training.TrainingStage;
import org.pushapp.model.training.UserExerciseProgress;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TrainingGenerator {

    public TrainingSession generateTrainingSession(UserDto user, UserExerciseProgress trainingExercises) {

        List<SkillDto> skills = trainingExercises.getSkills()
                .stream()
                .map(UserExerciseProgress.SkillProgress::getSkill)
                .toList();

        List<ExerciseDto> exerciseDtos = new ArrayList<>();
        trainingExercises.getSkills().forEach(s -> s.getExerciseProgress().forEach(e -> {
            ExerciseDto exercise = e.getExercise();
            exercise.setCurrentAmount(e.getCurrentValue());
            exerciseDtos.add(exercise);
        }));

        TrainingStage strength = new TrainingStage(TrainingType.STANDARD, "Strength", exerciseDtos);
        List<TrainingStage> stages = new ArrayList<>();
        stages.add(strength);

        return new TrainingSession(user, skills, stages);
    }
}