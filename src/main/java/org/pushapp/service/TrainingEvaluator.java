package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.training.ExerciseResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.session.Session;

import java.util.HashMap;
import java.util.Map;

public class TrainingEvaluator {

    public TrainingResult evaluate(Session evaluationSession) {
        Map<Exercise, ExerciseResult> results = evaluationSession.getResults();
        Map<Exercise, Integer> exercisesToUpdate = new HashMap<>();
        for (ExerciseResult er : results.values()) {
            exercisesToUpdate.put(er.getExercise(), er.getAchievedValue());
        }
        return new TrainingResult(exercisesToUpdate);
    }
}
