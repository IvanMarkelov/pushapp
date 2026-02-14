package org.pushapp.handler;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.dto.UserDto;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.training.UserExerciseProgress;
import org.pushapp.service.ExerciseService;
import org.pushapp.service.ProgressService;
import org.pushapp.service.TrainingService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PushAppSystem {

    private final ProgressService progressService;
    private final TrainingService trainingService;
    private final ExerciseService exerciseService;

    public PushAppSystem(ProgressService progressService,
                         TrainingService trainingService,
                         ExerciseService exerciseService) {
        this.progressService = progressService;
        this.trainingService = trainingService;
        this.exerciseService = exerciseService;
    }

    public void addSkillsToTrain(UserDto user, List<SkillDto> skills) {
        List<ExerciseDto> beginnerExercises = new ArrayList<>();
        for (SkillDto skill : skills) {
            beginnerExercises.add(exerciseService.getBeginnerExercise(skill));
        }
        progressService.addNewSkillsToProgress(user, beginnerExercises);
    }

    public TrainingSession createTrainingSession(UserDto user, List<SkillDto> skills) {
        UserExerciseProgress progress = progressService.getProgressOnActiveExercises(user, skills);
        return trainingService.generateTrainingSession(user, progress);
    }

    public TrainingResult processTrainingSessionResults(UserDto user, TrainingSession trainingSession) {
        TrainingResult trainingResult = trainingService.submitTrainingSession(trainingSession);
        progressService.updateProgress(user, trainingResult);
        return trainingResult;
    }

    public UserExerciseProgress getProgressForSkills(UserDto user, List<SkillDto> skills) {
        return progressService.getProgressForSkills(user, skills);
    }
}
