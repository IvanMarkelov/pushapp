package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.training.session.EvaluationSession;
import org.pushapp.model.training.session.TrainingSession;
import org.pushapp.model.user.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TrainingGenerator {

    public TrainingSession generateTrainingSession(User user, Map<Exercise, Integer> trainingExercises) {
        return new TrainingSession(user, trainingExercises);
    }

    public EvaluationSession generateEvaluationSession(User user, List<List<Exercise>> exerciseProgressions) {
        return new EvaluationSession(user, exerciseProgressions);
    }
}