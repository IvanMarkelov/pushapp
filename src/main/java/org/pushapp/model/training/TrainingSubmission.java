package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.dto.UserDto;

import java.util.Map;
import java.util.UUID;

@Getter
public class TrainingSubmission {

    private final UUID sessionId;
    private final UserDto user;
    private final Map<String, Integer> results;

    public TrainingSubmission(UUID sessionId, UserDto user, Map<String, Integer> results) {
        this.sessionId = sessionId;
        this.user = user;
        this.results = results;
    }

    public void submitExerciseResult(String exerciseId, Integer achievedAmount) {
        results.put(exerciseId, achievedAmount);
    }
}
