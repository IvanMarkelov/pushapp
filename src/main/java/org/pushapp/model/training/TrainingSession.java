package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.skill.Exercise;
import org.pushapp.model.user.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Getter
public class TrainingSession {

    private UUID sessionId;
    private User user;
    private List<Exercise> trainingExercises;
    private Map<Long, ExerciseResult> results;

    public TrainingSession(User user, List<Exercise> trainingExercises) {
        sessionId = UUID.randomUUID();
        this.user = user;
        this.trainingExercises = trainingExercises;
        results = new HashMap<>();
    }

    public void submitExerciseResult(ExerciseResult exerciseResult) {
        results.put(exerciseResult.getExerciseId(), exerciseResult);
    }
}
