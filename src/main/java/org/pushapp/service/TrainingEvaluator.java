package org.pushapp.service;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.ExerciseResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.TrainingSession;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TrainingEvaluator {

    private final ExerciseService exerciseService;

    public TrainingEvaluator(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    public TrainingResult evaluateTrainingSession(TrainingSession session) {
        List<ExerciseResult> results = session.getResults();
        List<ExerciseDto> exercisesToUnlock = new ArrayList<>();
        for (ExerciseResult e : results) {
            ExerciseDto exerciseById = exerciseService.getExerciseById(Long.valueOf(e.getExercise().getExerciseId()));
            if (e.getAchievedValue() >= exerciseById.getRequiredValue()) {
                exercisesToUnlock.add(exerciseService.getNextExerciseInProgression(exerciseById));
            }
        }
        return new TrainingResult(results, exercisesToUnlock);
    }
}
