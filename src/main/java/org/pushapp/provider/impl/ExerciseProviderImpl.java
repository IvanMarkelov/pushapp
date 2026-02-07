package org.pushapp.provider.impl;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.ProgressionType;
import org.pushapp.model.skill.Skill;
import org.pushapp.provider.ExerciseProvider;

import java.util.*;
import java.util.stream.Collectors;

public class ExerciseProviderImpl implements ExerciseProvider {

    private final Map<Skill, List<Exercise>> skillExerciseMap = new HashMap<>();

    @Override
    public void addExercise(Exercise exercise) {
        skillExerciseMap.computeIfAbsent(exercise.getSkill(), (x) -> new ArrayList<>()).add(exercise);
    }

    @Override
    public List<Exercise> getBeginnerExercises(Skill skill) {
        List<Exercise> exercises = skillExerciseMap.get(skill);
        return exercises.stream()
                .filter(ex -> ex.getPrerequisiteExercises() == null)
                .toList();
    }

    @Override
    public List<Exercise> getMasterExercises(Skill skill) {
        List<Exercise> exercises = skillExerciseMap.get(skill);
        Set<Exercise> prerequisites = exercises.stream()
                .filter(ex -> ex.getPrerequisiteExercises() != null)
                .flatMap(ex -> ex.getPrerequisiteExercises().stream())
                .collect(Collectors.toSet());
        return exercises.stream()
                .filter(ex -> !prerequisites.contains(ex)
                        && ex.getProgressionType().equals(ProgressionType.MAIN))
                .toList();
    }

    @Override
    public List<Exercise> getNextExercisesInProgression(Exercise exercise) {
        Skill skill = exercise.getSkill();
        List<Exercise> exercises = skillExerciseMap.get(skill);
        return exercises.stream()
                .filter(ex -> ex.getPrerequisiteExercises() != null && ex.getPrerequisiteExercises().contains(exercise))
                .toList();
    }

    @Override
    public List<Exercise> getMainExerciseProgression(Skill skill) {
        return skillExerciseMap.get(skill).stream()
                .filter(ex -> ex.getProgressionType()
                        .equals(ProgressionType.MAIN))
                .toList();
    }
}
