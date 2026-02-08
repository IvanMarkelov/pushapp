package org.pushapp.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.pushapp.model.skill.ProgressionType;
import org.pushapp.model.skill.RequirementType;

import java.io.Serial;
import java.io.Serializable;

@AllArgsConstructor
@Getter
public class ExerciseDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String exerciseId;
    private String skillId;
    private ProgressionType progressionType;
    private String title;
    private String description;
    private int setsAmount;
    private RequirementType requirementType;
    private int minimalValue;
    private int requiredValue;
    private int difficultyOrder;
    private boolean isTwoSides;
    private int currentValue;
}
