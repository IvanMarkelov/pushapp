package org.pushapp.service;

import org.pushapp.model.skill.Skill;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.user.User;

import java.util.Set;

public class TrainingService {

    TrainingEvaluator evaluator;
    TrainingGenerator generator;

    public TrainingService(TrainingEvaluator evaluator, TrainingGenerator generator) {
        this.evaluator = evaluator;
        this.generator = generator;
    }

    public TrainingSession generateTrainingSession(User user, Set<Skill> skillsToTrain) {
        return generator.generateTrainingSession(user, skillsToTrain);
    }

    public TrainingResult submitTrainingSession(TrainingSession trainingSession) {
        return evaluator.evaluate(trainingSession);
    }
}
