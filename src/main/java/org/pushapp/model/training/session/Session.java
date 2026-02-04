package org.pushapp.model.training.session;

import lombok.Getter;
import org.pushapp.model.skill.Exercise;
import org.pushapp.model.training.ExerciseResult;
import org.pushapp.model.user.User;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public abstract class Session {

    private final UUID sessionId;
    private final User user;
    private final Map<Exercise, ExerciseResult> results;

    public Session(User user) {
        sessionId = UUID.randomUUID();
        this.user = user;
        results = new HashMap<>();
    }

    public void submitExerciseResult(Exercise exercise, ExerciseResult exerciseResult) {
        results.put(exercise, exerciseResult);
    }
}
