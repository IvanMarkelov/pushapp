package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.skill.Exercise;

@Getter
public class ExerciseResult {
    private Exercise exercise;
    private int achievedValue;

    public ExerciseResult(Exercise exercise, int achievedValue) {
        this.exercise = exercise;
        this.achievedValue = achievedValue;
    }
}
