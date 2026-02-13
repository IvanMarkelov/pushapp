package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.Session;
import org.pushapp.model.dto.UserDto;

@Getter
public class TrainingSession extends Session {

    private final UserExerciseProgress trainingExercises;

    public TrainingSession(UserDto user, UserExerciseProgress trainingExercises) {
        super(user);
        this.trainingExercises = trainingExercises;
    }
}
