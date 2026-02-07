package org.pushapp.model.skill;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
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
    private int difficultyOrder;

    @Override
    public String toString() {
        return "Exercise{" +
                "title='" + title + '\'' +
                '}';
    }
}
