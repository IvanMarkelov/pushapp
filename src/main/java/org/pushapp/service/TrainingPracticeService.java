package org.pushapp.service;

import org.pushapp.model.Skill;
import org.pushapp.model.TrainingResult;
import org.pushapp.model.TrainingSession;
import org.pushapp.model.user.User;

import java.util.Set;

public class TrainingPracticeService implements TrainingService {

    TrainingEvaluator evaluator;
    TrainingProgramGenerator generator;

    public TrainingPracticeService(TrainingEvaluator evaluator,
                                   TrainingProgramGenerator generator) {
        this.evaluator = evaluator;
        this.generator = generator;
    }

    public TrainingSession generateTrainingSession(User user, Set<Skill> skillsToTrain) {
        return generator.generateTrainingProgram(user, skillsToTrain);
    }

    public TrainingResult submitTrainingSession(TrainingSession trainingSession) {
        return evaluator.evaluateTraining(trainingSession);
    }
}
