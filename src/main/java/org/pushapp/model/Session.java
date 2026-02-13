package org.pushapp.model;

import lombok.Getter;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.UserDto;
import org.pushapp.model.dto.ExerciseResult;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public abstract class Session {

    private final UUID sessionId;
    private final UserDto user;
    private final Map<ExerciseDto, ExerciseResult> results;

    public Session(UserDto user) {
        sessionId = UUID.randomUUID();
        this.user = user;
        results = new HashMap<>();
    }

    public void submitExerciseResult(ExerciseDto exercise, ExerciseResult exerciseResult) {
        results.put(exercise, exerciseResult);
    }
}
