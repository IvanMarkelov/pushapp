package org.pushapp.model.dto;

import lombok.Getter;
import lombok.Setter;
import org.pushapp.model.entity.enums.MuscleGroup;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;
import org.pushapp.model.entity.enums.TrainingGroup;

import java.util.List;

@Getter
@Setter
public class PhysicalExerciseDto extends ExerciseDto {

    private TrainingGroup trainingGroup;
    private List<MuscleGroup> muscleGroups;
    private boolean isTwoSides;

    public PhysicalExerciseDto() {
    }

    public PhysicalExerciseDto(ProgressionType progressionType,
                               String title, String description, int setsAmount,
                               RequirementType requirementType, int minimalValue, int requiredValue,
                               int difficultyOrder, TrainingGroup trainingGroup,
                               List<MuscleGroup> muscleGroups, boolean isTwoSides) {
        super(progressionType, title, description,
                setsAmount, requirementType, minimalValue,
                requiredValue, difficultyOrder);
        this.trainingGroup = trainingGroup;
        this.muscleGroups = muscleGroups;
        this.isTwoSides = isTwoSides;
    }
}
