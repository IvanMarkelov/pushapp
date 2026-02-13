package org.pushapp.model.dto;

import lombok.Getter;
import org.pushapp.model.dto.ExerciseDto;

@Getter
public class ExerciseResult {
    private ExerciseDto exercise;
    private int achievedValue;

    public ExerciseResult(ExerciseDto exercise, int achievedValue) {
        this.exercise = exercise;
        this.achievedValue = achievedValue;
    }
}
