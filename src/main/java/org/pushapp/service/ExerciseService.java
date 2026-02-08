package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.provider.ExerciseProvider;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExerciseService {

    private final ExerciseProvider exerciseProvider;

    public ExerciseService(ExerciseProvider exerciseProvider) {
        this.exerciseProvider = exerciseProvider;
    }

    public List<Exercise> getBeginnerExercises(List<Skill> skills) {
        List<Exercise> beginnerExercises = new ArrayList<>();
        for (Skill skill : skills) {
            beginnerExercises.addAll(exerciseProvider.getLowestDifficultyExercisesForSkill(skill));
        }
        return beginnerExercises;
    }

    public List<List<Exercise>> getMainExerciseProgression(List<Skill> skills) {
        List<List<Exercise>> result = new ArrayList<>();
        for (Skill skill : skills) {
            result.add(exerciseProvider.getMainExercisesForSkill(skill));
        }
        return result;
    }

    public List<Exercise> getNextExerciseInProgression(Exercise exercise) {
        return exerciseProvider.getHigherDifficultyExercises(exercise);
    }
}