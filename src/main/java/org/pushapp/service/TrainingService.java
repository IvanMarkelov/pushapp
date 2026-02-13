package org.pushapp.service;

import org.pushapp.model.dto.*;
import org.pushapp.model.evaluation.EvaluationResult;
import org.pushapp.model.evaluation.UserEvaluationProgram;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.evaluation.EvaluationSession;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.training.UserExerciseProgress;
import org.springframework.stereotype.Service;

@Service
public class TrainingService {

    TrainingEvaluator evaluator;
    TrainingGenerator generator;

    public TrainingService(TrainingEvaluator evaluator, TrainingGenerator generator) {
        this.evaluator = evaluator;
        this.generator = generator;
    }

    public TrainingSession generateTrainingSession(UserDto user, UserExerciseProgress activeExercisesStats) {
        return generator.generateTrainingSession(user, activeExercisesStats);
    }

    public TrainingResult submitTrainingSession(TrainingSession trainingSession) {
        return evaluator.evaluateTrainingSession(trainingSession);
    }

    public EvaluationSession generateEvaluationSession(UserDto user, UserEvaluationProgram exerciseProgressions) {
        return generator.generateEvaluationSession(user, exerciseProgressions);
    }

    public EvaluationResult submitEvaluationResult(EvaluationSession evaluation) {
        return evaluator.evaluateSession(evaluation);
    }
}
