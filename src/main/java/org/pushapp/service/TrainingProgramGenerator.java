package org.pushapp.service;

import org.pushapp.model.Skill;
import org.pushapp.model.TrainingSession;
import org.pushapp.model.user.User;

import java.util.Set;

public interface TrainingProgramGenerator {

    TrainingSession generateTrainingProgram(User user, Set<Skill> skills);
}
