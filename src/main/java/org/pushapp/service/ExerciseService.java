package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.provider.ExerciseProvider;

import java.util.*;

public class ExerciseService {

    private final ExerciseProvider exerciseProvider;

    public ExerciseService(ExerciseProvider exerciseProvider) {
        this.exerciseProvider = exerciseProvider;
    }

    public List<Exercise> getBeginnerExercises(List<Skill> skills) {
        List<Exercise> beginnerExercises = new ArrayList<>();
        for (Skill skill : skills) {
            beginnerExercises.addAll(exerciseProvider.getBeginnerExercises(skill));
        }
        return beginnerExercises;
    }

    public List<List<Exercise>> getMainExerciseProgression(List<Skill> skills) {
        List<List<Exercise>> result = new ArrayList<>();
        for (Skill skill : skills) {
            List<Exercise> mainExerciseProgression = exerciseProvider.getMainExerciseProgression(skill);
            result.add(topologicalSort(mainExerciseProgression));
        }
        return result;
    }

    public List<Exercise> getNextExerciseInProgression(Exercise exercise) {
        return exerciseProvider.getNextExercisesInProgression(exercise);
    }

    public List<Exercise> topologicalSort(List<Exercise> exercises) {
        Map<Exercise, List<Exercise>> graph = new HashMap<>();
        Map<Exercise, Integer> inDegree = new HashMap<>();
        for (Exercise ex : exercises) {
            List<Exercise> prerequisiteExercises = ex.getPrerequisiteExercises();
            graph.computeIfAbsent(ex, (x) -> new ArrayList<>());

            if (prerequisiteExercises != null) {
                for (Exercise prereq : prerequisiteExercises) {
                    graph.computeIfAbsent(prereq, (x) -> new ArrayList<>()).add(ex);
                }
                inDegree.put(ex, prerequisiteExercises.size());
            } else {
                inDegree.put(ex, 0);
            }
        }

        Queue<Exercise> queue = new LinkedList<>();
        for (Exercise ex : inDegree.keySet()) {
            if (inDegree.get(ex) == 0) {
                queue.add(ex);
            }
        }

        List<Exercise> sorted = new ArrayList<>();
        while (!queue.isEmpty()) {
            Exercise current = queue.poll();
            sorted.add(current);
            for (Exercise dependent : graph.get(current)) {
                inDegree.put(dependent, inDegree.get(dependent) - 1);
                if (inDegree.get(dependent) == 0) {
                    queue.add(dependent);
                }
            }
        }
        return sorted;
    }
}
