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
                            String title, String description,
                            int setsAmount, RequirementType requirementType,
                            int minimalValue, int requiredValue,
                            int difficultyOrder, TrainingGroup trainingGroup,
                            List<MuscleGroup> muscleGroups, boolean isTwoSides) {
        super(exerciseId, skill, progressionType, title, description, setsAmount, requirementType, minimalValue, requiredValue, difficultyOrder);
        this.trainingGroup = trainingGroup;
        this.muscleGroups = muscleGroups;
        this.isTwoSides = isTwoSides;
    }
}
