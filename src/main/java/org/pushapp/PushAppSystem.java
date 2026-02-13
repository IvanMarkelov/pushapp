package org.pushapp;

import org.pushapp.model.dto.*;
import org.pushapp.model.evaluation.EvaluationResult;
import org.pushapp.model.evaluation.UserEvaluationProgram;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.evaluation.EvaluationSession;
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

    public EvaluationSession createEvaluationSession(UserDto user, List<SkillDto> skills) {
        UserEvaluationProgram evaluationProgram = new UserEvaluationProgram();
        for (SkillDto skill : skills) {
            evaluationProgram.addProgression(skill, exerciseService.getExerciseProgression(skill));
        }
        return trainingService.generateEvaluationSession(user, evaluationProgram);
    }

    public TrainingResult processTrainingSessionResults(UserDto user, TrainingSession trainingSession) {
        TrainingResult trainingResult = trainingService.submitTrainingSession(trainingSession);
        progressService.updateProgress(user, trainingResult);
        return trainingResult;
    }

    public EvaluationResult processEvaluationSessionResult(UserDto user, EvaluationSession trainingSession) {
        EvaluationResult evaluationResult = trainingService.submitEvaluationResult(trainingSession);
        progressService.addEvaluationResults(user, evaluationResult);
        return evaluationResult;
    }

    public UserExerciseProgress getProgressForSkills(UserDto user, List<SkillDto> skills) {
        return progressService.getProgressForSkills(user, skills);
    }
}
