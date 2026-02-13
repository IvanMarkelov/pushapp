package org.pushapp.service;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.evaluation.EvaluationResult;
import org.pushapp.model.dto.ExerciseResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.evaluation.EvaluationSession;
import org.pushapp.model.training.TrainingSession;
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

    public TrainingResult evaluateTrainingSession(TrainingSession session) {
        Map<ExerciseDto, ExerciseResult> results = session.getResults();
        Map<ExerciseDto, Integer> exercisesToUpdate = new HashMap<>();
        List<ExerciseDto> exercisesToUnlock = new ArrayList<>();
        for (Map.Entry<ExerciseDto, ExerciseResult> e : results.entrySet()) {
            exercisesToUpdate.put(e.getKey(), e.getValue().getAchievedValue());
            if (e.getValue().getAchievedValue() >= e.getKey().getRequiredValue()) {
                exercisesToUnlock.add(exerciseService.getNextExerciseInProgression(e.getKey()));
            }
        }
        return new TrainingResult(exercisesToUpdate, exercisesToUnlock);
    }

    public EvaluationResult evaluateSession(EvaluationSession session) {
        List<SkillDto> skills = new ArrayList<>();
        Map<ExerciseDto, ExerciseResult> results = session.getResults();
        Map<ExerciseDto, Integer> exercisesToUpdate = new HashMap<>();
        for (Map.Entry<ExerciseDto, ExerciseResult> e : results.entrySet()) {
            exercisesToUpdate.put(e.getKey(), e.getValue().getAchievedValue());
        }
        return new EvaluationResult(List.of(), exercisesToUpdate);
    }
}
