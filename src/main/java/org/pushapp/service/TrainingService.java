package org.pushapp.service;

import org.pushapp.model.Skill;
import org.pushapp.model.TrainingResult;
import org.pushapp.model.TrainingSession;
import org.pushapp.model.user.User;

import java.util.Set;

public interface TrainingService {

    TrainingSession generateTrainingSession(User user, Set<Skill> skillsToTrain);

    TrainingResult submitTrainingSession(TrainingSession trainingSession);
}
