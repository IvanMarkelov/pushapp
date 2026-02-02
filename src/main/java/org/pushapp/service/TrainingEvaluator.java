package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.training.ExerciseResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.TrainingSession;

import java.util.*;

public class TrainingEvaluator {
    public TrainingResult evaluate(TrainingSession trainingSession) {
        Map<Long, ExerciseResult> results = trainingSession.getResults();
        List<Exercise> trainingExercises = trainingSession.getTrainingExercises();
        Set<Exercise> exercisesToLevelUp = new HashSet<>();
        Map<Exercise, Integer> exercisesToUpdate = new HashMap<>();
        for (Exercise exercise : trainingExercises) {
            ExerciseResult exerciseResult = results.get(exercise.getExerciseId());
            if (exerciseResult.getAchievedValue() >= exercise.getGoalValue()) {
                exercisesToLevelUp.add(exercise);
            }
            exercisesToUpdate.put(exercise, exerciseResult.getAchievedValue());
        }
        return new TrainingResult(exercisesToLevelUp, exercisesToUpdate);
    }
}
