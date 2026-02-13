package org.pushapp.model.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import org.pushapp.model.entity.enums.MuscleGroup;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;
import org.pushapp.model.entity.enums.TrainingGroup;

import java.util.List;

@Entity
@DiscriminatorValue("PH")
public class PhysicalExercise extends Exercise {

    private TrainingGroup trainingGroup;
    private List<MuscleGroup> muscleGroups;
    private boolean isTwoSides;

    public PhysicalExercise() {

    }

    public PhysicalExercise(Skill skill,
                            ProgressionType progressionType,
                            String title, String description,
                            int setsAmount, RequirementType requirementType,
                            int minimalValue, int requiredValue,
                            int difficultyOrder,
                            TrainingGroup trainingGroup,
                            List<MuscleGroup> muscleGroups,
                            boolean isTwoSides) {
        super(skill, progressionType, title, description, setsAmount, requirementType, minimalValue, requiredValue, difficultyOrder);
        this.trainingGroup = trainingGroup;
        this.muscleGroups = muscleGroups;
        this.isTwoSides = isTwoSides;
    }
}
