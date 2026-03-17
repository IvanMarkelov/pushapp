package org.pushapp.model.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;

import java.io.Serial;
import java.io.Serializable;

@Data
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = PhysicalExerciseDto.class, name = "physical"),
})
public abstract class ExerciseDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String exerciseId;
    private ProgressionType progressionType;
    private String title;
    private String description;
    private int sets;
    private RequirementType requirementType;
    private int minimalAmount;
    private int currentAmount;
    private int recommendedAmount;
    private boolean isTwoSided;
    private int difficultyOrder;

    public ExerciseDto() {
    }

    public ExerciseDto(ProgressionType progressionType,
                       String title, String description, int sets,
                       RequirementType requirementType, int minimalAmount, int recommendedAmount,
                       int difficultyOrder) {
        this.progressionType = progressionType;
        this.title = title;
        this.description = description;
        this.sets = sets;
        this.requirementType = requirementType;
        this.minimalAmount = minimalAmount;
        this.recommendedAmount = recommendedAmount;
        this.difficultyOrder = difficultyOrder;
    }
}
