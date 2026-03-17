package org.pushapp.service;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.ExerciseResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.TrainingSubmission;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class TrainingEvaluator {

    private final ExerciseService exerciseService;

    public TrainingEvaluator(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    public TrainingResult evaluateTrainingSession(TrainingSubmission session) {
        Map<String, Integer> results = session.getResults();
        List<ExerciseDto> exercisesToUnlock = new ArrayList<>();
        List<ExerciseResult> updated = new ArrayList<>();
        for (Map.Entry<String, Integer> e : results.entrySet()) {
            ExerciseDto exerciseById = exerciseService.getExerciseById(Long.valueOf(e.getKey()));
            if (e.getValue() >= exerciseById.getRecommendedAmount()) {
                exercisesToUnlock.add(exerciseService.getNextExerciseInProgression(exerciseById));
            }
            updated.add(new ExerciseResult(exerciseById, e.getValue()));
        }
        return new TrainingResult(updated, exercisesToUnlock);
    }
}
