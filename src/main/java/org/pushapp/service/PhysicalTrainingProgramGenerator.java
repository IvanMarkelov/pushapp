package org.pushapp.service;

import org.pushapp.model.Exercise;
import org.pushapp.model.Session;
import org.pushapp.model.Skill;
import org.pushapp.model.TrainingSession;
import org.pushapp.model.user.User;
import org.pushapp.provider.AppProvider;
import org.pushapp.provider.AppProviderImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class PhysicalTrainingProgramGenerator implements TrainingProgramGenerator {

    AppProvider appProvider;

    public PhysicalTrainingProgramGenerator() {
        this.appProvider = new AppProviderImpl();
    }

    @Override
    public TrainingSession generateTrainingProgram(User user, Set<Skill> skills) {
        List<Exercise> exercises = new ArrayList<>();
        for (Skill skill : skills) {
//            exercises.add(skill.getWarmup());
            exercises.addAll(user.getProfile().getActiveExercises(skill));
//            exercises.add(skill.getCooling());
        }
        return builder.build();
    }
}
