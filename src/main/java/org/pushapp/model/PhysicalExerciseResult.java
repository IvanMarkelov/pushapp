package org.pushapp.model;

public class PhysicalExerciseResult extends ExerciseResult {
    private final int finalAmount;

    public PhysicalExerciseResult(long exerciseId, int finalAmount) {
        super(exerciseId);
        this.finalAmount = finalAmount;
    }
}
