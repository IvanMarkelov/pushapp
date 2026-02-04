package org.pushapp;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.training.session.EvaluationSession;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.session.Session;
import org.pushapp.model.training.session.TrainingSession;
import org.pushapp.model.user.ProgressInfo;
import org.pushapp.model.user.User;
import org.pushapp.service.ProgressManager;
import org.pushapp.service.TrainingService;

import java.util.Map;
import java.util.Set;

public class PushAppSystem {

    private final ProgressManager progressManager;
    private final TrainingService trainingService;

    public PushAppSystem(ProgressManager progressManager,
                         TrainingService trainingService) {
        this.progressManager = progressManager;
        this.trainingService = trainingService;
    }

    public void learnNewSkills(User user, Set<Skill> skills) {
        progressManager.addNewSkillsToProgress(user, skills);
    }

    public TrainingSession createTrainingSession(User user, Set<Skill> skills) {
        Map<Exercise, Integer> activeExercisesStats = progressManager.getActiveExercisesStats(user, skills);
        return trainingService.generateTrainingSession(user, activeExercisesStats);
    }

    public TrainingResult processTrainingSessionResults(User user, Session trainingSession) {
        TrainingResult trainingResult = trainingService.submitTrainingSession(trainingSession);
        progressManager.updateProgress(user, trainingResult);
        return trainingResult;
    }

    public ProgressInfo viewProgress(User user, Set<Skill> skills) {
        return progressManager.viewProgress(user, skills);
    }

    public EvaluationSession createEvaluationSession(User user, Set<Skill> skills) {
        return trainingService.generateEvaluationSession(user, skills);
    }
}
