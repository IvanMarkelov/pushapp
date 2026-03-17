package org.pushapp.service;

import org.pushapp.model.dto.UserDto;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.training.TrainingSubmission;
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

    public TrainingResult submitTrainingSession(TrainingSubmission trainingSubmission) {
        return evaluator.evaluateTrainingSession(trainingSubmission);
    }
}
