package org.pushapp.mapper;

import org.pushapp.model.dto.EvaluationSessionDto;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.ExerciseResultDto;
import org.pushapp.model.dto.TrainingSessionDto;
import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.PhysicalExercise;
import org.pushapp.model.training.ExerciseResult;
import org.pushapp.model.training.session.EvaluationSession;
import org.pushapp.model.training.session.TrainingSession;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class DtoMapper {


    public TrainingSessionDto mapToTrainingSessionDto(TrainingSession trainingSession) {
        TrainingSessionDto trainingSessionDto = new TrainingSessionDto(trainingSession.getSessionId(), trainingSession.getUser().getUserId());
        for (Map.Entry<Exercise, Integer> entry : trainingSession.getTrainingExercises().entrySet()) {
            // TODO lousy cast to physical exercise class
            trainingSessionDto.addExercise(mapToExerciseDto((PhysicalExercise) entry.getKey(), entry.getValue()));
        }

        return trainingSessionDto;
    }

    public EvaluationSessionDto mapToEvaluationSessionDto(EvaluationSession evaluationSession) {
        EvaluationSessionDto evaluationSessionDto = new EvaluationSessionDto(evaluationSession.getSessionId(),
                evaluationSession.getUser().getUserId());
        for (List<Exercise> list : evaluationSession.getExerciseProgressions()) {
            evaluationSessionDto.addProgression(list.stream().map(e -> mapToExerciseDto((PhysicalExercise) e)).toList());
        }
        return evaluationSessionDto;
    }

    public ExerciseDto mapToExerciseDto(PhysicalExercise exercise) {
        return new ExerciseDto(
                exercise.getExerciseId(), exercise.getSkill().getSkillId(),
                exercise.getProgressionType(), exercise.getTitle(), exercise.getDescription(),
                exercise.getSetsAmount(), exercise.getRequirementType(), exercise.getMinimalValue(),
                exercise.getRequiredValue(), exercise.getDifficultyOrder(), exercise.isTwoSides(),
                exercise.getMinimalValue()
        );
    }
    public ExerciseDto mapToExerciseDto(PhysicalExercise exercise, int currentValue) {
        return new ExerciseDto(
                exercise.getExerciseId(), exercise.getSkill().getSkillId(),
                exercise.getProgressionType(), exercise.getTitle(), exercise.getDescription(),
                exercise.getSetsAmount(), exercise.getRequirementType(), exercise.getMinimalValue(),
                exercise.getRequiredValue(), exercise.getDifficultyOrder(), exercise.isTwoSides(),
                currentValue
        );
    }

    public ExerciseResultDto mapToExerciseResultDto(ExerciseResult result) {
        return new ExerciseResultDto(result.getExercise().getExerciseId(), result.getAchievedValue());
    }
}
