package org.pushapp.model.dto;

import lombok.Data;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;

import java.io.Serial;
import java.io.Serializable;

@Data
public abstract class ExerciseDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String exerciseId;
    private ProgressionType progressionType;
    private String title;
    private String description;
    private int setsAmount;
    private RequirementType requirementType;
    private int minimalValue;
    private int requiredValue;
    private int difficultyOrder;

    public ExerciseDto() {
    }

    public ExerciseDto(ProgressionType progressionType,
                       String title, String description, int setsAmount,
                       RequirementType requirementType, int minimalValue, int requiredValue,
                       int difficultyOrder) {
        this.progressionType = progressionType;
        this.title = title;
        this.description = description;
        this.setsAmount = setsAmount;
        this.requirementType = requirementType;
        this.minimalValue = minimalValue;
        this.requiredValue = requiredValue;
        this.difficultyOrder = difficultyOrder;
    }
}
