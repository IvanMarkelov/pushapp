package org.pushapp.model.skill;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
public abstract class Exercise {

    private String exerciseId;
    private Skill skill;
    private ProgressionType progressionType;
    private String title;
    private String description;
    private int setsAmount;
    private RequirementType requirementType;
    private int minimalValue;
    private int requiredValue;
    @Setter
    private List<Exercise> prerequisiteExercises;

    public Exercise(String exerciseId, Skill skill,
                    ProgressionType progressionType,
                    String title, int setsAmount,
                    RequirementType requirementType,
                    int minimalValue, int requiredValue) {
        this.exerciseId = exerciseId;
        this.skill = skill;
        this.progressionType = progressionType;
        this.title = title;
        this.setsAmount = setsAmount;
        this.requirementType = requirementType;
        this.minimalValue = minimalValue;
        this.requiredValue = requiredValue;
    }

    public Exercise(String exerciseId, Skill skill, ProgressionType progressionType, String title, int setsAmount, RequirementType requirementType, int minimalValue, int requiredValue, List<Exercise> prerequisiteExercises) {
        this.exerciseId = exerciseId;
        this.skill = skill;
        this.progressionType = progressionType;
        this.title = title;
        this.setsAmount = setsAmount;
        this.requirementType = requirementType;
        this.minimalValue = minimalValue;
        this.requiredValue = requiredValue;
        this.prerequisiteExercises = prerequisiteExercises;
    }

    @Override
    public String toString() {
        return "Exercise{" +
                "title='" + title + '\'' +
                '}';
    }
}
