package org.pushapp.provider.impl;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.ProgressionType;
import org.pushapp.model.skill.Skill;
import org.pushapp.provider.ExerciseProvider;

import java.util.*;

public class ExerciseProviderImpl implements ExerciseProvider {

    private final Map<Skill, List<Exercise>> skillExerciseMap = new HashMap<>();

    @Override
    public void addExercise(Exercise exercise) {
        skillExerciseMap.computeIfAbsent(exercise.getSkill(), (x) -> new ArrayList<>()).add(exercise);
    }

    @Override
    public List<Exercise> getLowestDifficultyExercisesForSkill(Skill skill) {
        List<Exercise> exercises = skillExerciseMap.get(skill);
        return exercises.stream()
                .filter(ex -> ex.getDifficultyOrder() == 1)
                .toList();
    }

    @Override
    public List<Exercise> getHighestDifficultyExercisesForSkill(Skill skill) {
        List<Exercise> exercises = skillExerciseMap.get(skill);
        OptionalInt max = exercises.stream()
                .mapToInt(Exercise::getDifficultyOrder)
                .max();
        int maxDifficulty = max.orElse(1);
        return exercises.stream()
                .filter(ex -> ex.getDifficultyOrder() == maxDifficulty)
                .toList();
    }

    @Override
    public List<Exercise> getHigherDifficultyExercises(Exercise exercise) {
        int higherDifficulty = exercise.getDifficultyOrder() + 1;
        Skill skill = exercise.getSkill();
        List<Exercise> exercises = skillExerciseMap.get(skill);
        return exercises.stream()
                .filter(ex -> ex.getDifficultyOrder() == higherDifficulty)
                .toList();
    }

    @Override
    public List<Exercise> getLowerDifficultyExercises(Exercise exercise) {
        int lowerDifficulty = exercise.getDifficultyOrder() - 1;
        Skill skill = exercise.getSkill();
        List<Exercise> exercises = skillExerciseMap.get(skill);
        return exercises.stream()
                .filter(ex -> ex.getDifficultyOrder() == lowerDifficulty)
                .toList();
    }

    @Override
    public List<Exercise> getMainExercisesForSkill(Skill skill) {
        return skillExerciseMap.get(skill).stream()
                .filter(ex -> ex.getProgressionType()
                        .equals(ProgressionType.MAIN))
                .sorted(Comparator.comparingInt(Exercise::getDifficultyOrder))
                .toList();
    }
}
