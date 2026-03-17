package org.pushapp.model.training;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.TrainingType;

import java.util.List;

public record TrainingStage(
        TrainingType trainingType,
        String trainingTitle,
        List<ExerciseDto> exercises
) {

}
