package org.pushapp;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.session.EvaluationSession;
import org.pushapp.model.training.session.Session;
import org.pushapp.model.training.session.TrainingSession;
import org.pushapp.model.user.ProgressInfo;
import org.pushapp.model.user.User;
import org.pushapp.service.ExerciseService;
import org.pushapp.service.ProgressManager;
import org.pushapp.service.TrainingService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PushAppSystem {

    private final ProgressManager progressManager;
    private final TrainingService trainingService;
    private final ExerciseService exerciseService;

    public PushAppSystem(ProgressManager progressManager,
                         TrainingService trainingService,
                         ExerciseService exerciseService) {
        this.progressManager = progressManager;
        this.trainingService = trainingService;
        this.exerciseService = exerciseService;
    }

    public void learnNewSkills(User user, List<Skill> skills) {
        List<Exercise> beginnerExercises = exerciseService.getBeginnerExercises(skills);
        progressManager.addNewSkillsToProgress(user, beginnerExercises);
    }

    public TrainingSession createTrainingSession(User user, List<Skill> skills) {
        Map<Exercise, Integer> activeExercisesStats = progressManager.getCurrentUserExercisesForSkills(user, skills);
        return trainingService.generateTrainingSession(user, activeExercisesStats);
    }

    public TrainingResult processTrainingSessionResults(User user, Session trainingSession) {
        TrainingResult trainingResult = trainingService.submitTrainingSession(trainingSession);
        if (trainingSession instanceof TrainingSession) {
            progressManager.updateProgress(user, trainingResult);
        } else if (trainingSession instanceof EvaluationSession) {
            progressManager.addEvaluationResults(user, trainingResult);
        }
        return trainingResult;
    }

    public ProgressInfo viewProgress(User user, List<Skill> skills) {
        List<List<Exercise>> exercises = exerciseService.getMainExerciseProgression(skills);
        return progressManager.viewProgress(user, exercises);
    }

    public EvaluationSession createEvaluationSession(User user, List<Skill> skills) {
        List<List<Exercise>> exerciseProgressions = exerciseService.getMainExerciseProgression(skills);
        return trainingService.generateEvaluationSession(user, exerciseProgressions);
    }
}
