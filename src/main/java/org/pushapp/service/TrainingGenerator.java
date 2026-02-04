package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.training.session.EvaluationSession;
import org.pushapp.model.training.session.TrainingSession;
import org.pushapp.model.user.User;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class TrainingGenerator {

    public TrainingSession generateTrainingSession(User user, Map<Exercise, Integer> trainingExercisesWithStartingValues) {
        return new TrainingSession(user, trainingExercisesWithStartingValues);
    }

    public EvaluationSession generateEvaluationSession(User user, Set<Skill> skills) {
        return new EvaluationSession(user, skills.stream().map(Skill::getExerciseProgram).collect(Collectors.toSet()));
    }
}