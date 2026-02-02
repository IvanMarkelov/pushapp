package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.user.User;

import java.util.Set;

public class TrainingGenerator {

    // TODO progressManager in trainingGeneratorSeems iffy - look into it
    private final ProgressManager progressManager;

    public TrainingGenerator(ProgressManager progressManager) {
        this.progressManager = progressManager;
    }

    public TrainingSession generateTrainingSession(User user, Set<Skill> skillsToTrain) {
        Set<Exercise> activeExercises = progressManager.getActiveExercises(user, skillsToTrain);
        return new TrainingSession(user, activeExercises.stream().toList());
    }
}
