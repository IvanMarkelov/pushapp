package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.ExerciseResult;
import org.pushapp.model.dto.UserDto;

import java.util.*;

@Getter
public class TrainingSession {

    private final UUID sessionId;
    private final UserDto user;
    private final UserExerciseProgress trainingExercises;
    private final List<ExerciseResult> results;

    public TrainingSession(UserDto user, UserExerciseProgress trainingExercises) {
        sessionId = UUID.randomUUID();
        results = new ArrayList<>();
        this.user = user;
        this.trainingExercises = trainingExercises;
    }

    public void submitExerciseResult(ExerciseResult exerciseResult) {
        results.add(exerciseResult);
    }
}
