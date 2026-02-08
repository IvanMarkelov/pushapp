package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.training.ExerciseResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.session.Session;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TrainingEvaluator {

    private final ExerciseService exerciseService;

    public TrainingEvaluator(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    public TrainingResult evaluateTrainingSession(Session session) {
        Map<Exercise, ExerciseResult> results = session.getResults();
        Map<Exercise, Integer> exercisesToUpdate = new HashMap<>();
        List<Exercise> exercisesToUnlock = new ArrayList<>();
        for (Map.Entry<Exercise, ExerciseResult> e : results.entrySet()) {
            exercisesToUpdate.put(e.getKey(), e.getValue().getAchievedValue());
            if (e.getValue().getAchievedValue() >= e.getKey().getRequiredValue()) {
                exercisesToUnlock.addAll(exerciseService.getNextExerciseInProgression(e.getKey()));
            }
        }
        return new TrainingResult(exercisesToUpdate, exercisesToUnlock);
    }
}
