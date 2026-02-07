package org.pushapp.model.skill;

import lombok.Getter;

import java.util.List;

@Getter
public class PsysicalExercise extends Exercise {

    private TrainingGroup trainingGroup;
    private List<MuscleGroup> muscleGroups;
    private boolean isTwoSides;

    public PsysicalExercise(String exerciseId, Skill skill,
                            ProgressionType progressionType,
                            String title, int setsAmount,
                            RequirementType requirementType,
                            int minimalValue, int requiredValue,
                            TrainingGroup trainingGroup,
                            List<MuscleGroup> muscleGroups,
                            boolean isTwoSides) {
        super(exerciseId, skill, progressionType, title, setsAmount, requirementType, minimalValue, requiredValue);
        this.trainingGroup = trainingGroup;
        this.muscleGroups = muscleGroups;
        this.isTwoSides = isTwoSides;
    }

    public PsysicalExercise(String exerciseId, Skill skill,
                            ProgressionType progressionType,
                            String title, int setsAmount,
                            RequirementType requirementType,
                            int minimalValue, int requiredValue,
                            List<Exercise> prerequisiteExercises,
                            TrainingGroup trainingGroup,
                            List<MuscleGroup> muscleGroups,
                            boolean isTwoSides) {
        super(exerciseId, skill, progressionType, title, setsAmount, requirementType, minimalValue, requiredValue, prerequisiteExercises);
        this.trainingGroup = trainingGroup;
        this.muscleGroups = muscleGroups;
        this.isTwoSides = isTwoSides;
    }
}
