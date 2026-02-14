package org.pushapp.service;

import org.pushapp.model.dto.UserDto;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.training.UserExerciseProgress;
import org.springframework.stereotype.Service;

@Service
public class TrainingGenerator {

    public TrainingSession generateTrainingSession(UserDto user, UserExerciseProgress trainingExercises) {
        return new TrainingSession(user, trainingExercises);
    }
}