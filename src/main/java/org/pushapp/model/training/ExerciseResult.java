package org.pushapp.model.training;

import lombok.Getter;

@Getter
public class ExerciseResult {
    private Long exerciseId;
    private int achievedValue;

    public ExerciseResult(Long exerciseId, int achievedValue) {
        this.exerciseId = exerciseId;
        this.achievedValue = achievedValue;
    }
}
