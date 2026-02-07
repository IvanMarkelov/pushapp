package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.training.ExerciseResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.session.Session;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public TrainingResult evaluate(Session session) {
        Map<Exercise, ExerciseResult> results = session.getResults();
        Map<Exercise, Integer> exercisesToUpdate = new HashMap<>();
        for (Map.Entry<Exercise, ExerciseResult> e : results.entrySet()) {
            Exercise currentLevelExercise = e.getKey();
            // TODO need a rewrite - not prerequisites progression but linear and
            //  the only exercises we keep progress of are in linear progression anyway
            // skills can use that prerequisite branching structure though
            List<Exercise> exercises = exerciseService.getMainExerciseProgression(List.of(currentLevelExercise.getSkill())).get(0);
            for (Exercise ex : exercises) {
                if (!ex.equals(currentLevelExercise)) {
                    exercisesToUpdate.put(ex, ex.getRequiredValue());
                } else {
                    exercisesToUpdate.put(ex, e.getValue().getAchievedValue());
                    break;
                }
            }
        }
        return new TrainingResult(exercisesToUpdate, List.of());
    }
}
