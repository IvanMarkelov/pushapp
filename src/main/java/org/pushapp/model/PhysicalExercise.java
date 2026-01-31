package org.pushapp.model;

import lombok.Getter;

@Getter
public class PhysicalExercise extends Exercise {

    private final ExerciseType exerciseType;
    private final MuscleGroup muscleGroup;
    private final boolean isTwoSided;
    private final boolean isTimed;
    private final boolean isFixed;
    private final int sets;
    private final int minAmount;
    private final int goalAmount;

    public PhysicalExercise(long id, String title, String description,
                            ExerciseType exerciseType, MuscleGroup muscleGroup,
                            boolean isTwoSided, boolean isTimed, boolean isFixed,
                            int sets, int minAmount, int goalAmount) {
        super(id, title, description);
        this.exerciseType = exerciseType;
        this.muscleGroup = muscleGroup;
        this.isTwoSided = isTwoSided;
        this.isTimed = isTimed;
        this.isFixed = isFixed;
        this.sets = sets;
        this.minAmount = minAmount;
        this.goalAmount = goalAmount;
    }
}
