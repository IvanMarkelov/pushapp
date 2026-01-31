package org.pushapp.model;

import lombok.Getter;

public abstract class ExerciseResult {

    @Getter
    private final long exerciseId;

    public ExerciseResult(long exerciseId) {
        this.exerciseId = exerciseId;
    }
}
