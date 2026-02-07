package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.session.EvaluationSession;
import org.pushapp.model.training.session.Session;
import org.pushapp.model.training.session.TrainingSession;
import org.pushapp.model.user.User;

import java.util.List;
import java.util.Map;

public class TrainingService {

    TrainingEvaluator evaluator;
    TrainingGenerator generator;

    public TrainingService(TrainingEvaluator evaluator, TrainingGenerator generator) {
        this.evaluator = evaluator;
        this.generator = generator;
    }

    public TrainingSession generateTrainingSession(User user, Map<Exercise, Integer> activeExercisesStats) {
        return generator.generateTrainingSession(user, activeExercisesStats);
    }

    public TrainingResult submitTrainingSession(Session trainingSession) {
        return evaluator.evaluateTrainingSession(trainingSession);
    }

    public EvaluationSession generateEvaluationSession(User user, List<List<Exercise>> exerciseProgressions) {
        return generator.generateEvaluationSession(user, exerciseProgressions);
    }

    public TrainingResult submitEvaluationSession(Session evaluationSession) {
        return evaluator.evaluate(evaluationSession);
    }
}
