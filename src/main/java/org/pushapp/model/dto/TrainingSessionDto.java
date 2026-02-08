package org.pushapp.model.dto;

import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;
import java.util.*;

@Getter
public class TrainingSessionDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private final UUID sessionId;
    private final String userId;
    private final List<ExerciseDto> trainingExercises = new ArrayList<>();

    public TrainingSessionDto(UUID sessionId, String userId) {
        this.sessionId = sessionId;
        this.userId = userId;
    }

    public void addExercise(ExerciseDto exerciseDto) {
        trainingExercises.add(exerciseDto);
    }
}
