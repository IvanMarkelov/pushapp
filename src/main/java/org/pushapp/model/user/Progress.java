package org.pushapp.model.user;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Progress {

    Map<Exercise, Integer> currentExerciseStats = new HashMap<>();
    Map<Skill, Exercise> activeExercisesForSkills = new HashMap<>();

    public void addSkillsWithDefaultValues(Set<Skill> skills) {
        for (Skill skill : skills) {
            Exercise beginnerExercise = skill.getBeginnerExercise();
            activeExercisesForSkills.put(skill, beginnerExercise);
            currentExerciseStats.put(beginnerExercise, beginnerExercise.getMinimalValue());
        }
    }

    public ProgressInfo showProgressInfo(Set<Skill> skills) {
        ProgressInfo progressInfo = new ProgressInfo();
        for (Skill sk : skills) {
            Exercise activeExercise = activeExercisesForSkills.get(sk);
            progressInfo.addProgress(sk.getName(), activeExercise.getTitle(), currentExerciseStats.get(activeExercise));
        }
        return progressInfo;
    }

    public Set<Exercise> getActiveExercises(Set<Skill> skills) {
        Set<Exercise> activeExercises = new HashSet<>();
        for (Skill s : skills) {
            activeExercises.add(activeExercisesForSkills.get(s));
        }
        return activeExercises;
    }

    public int getExerciseStats(Exercise exercise) {
        return currentExerciseStats.get(exercise);
    }
    public void updateExerciseStats(Exercise exercise, int updatedValue) {
        // evaluation iffy
        if (!currentExerciseStats.containsKey(exercise)) {
            swapActiveExerciseForSkill(exercise);
        }
        currentExerciseStats.put(exercise, updatedValue);
        if (exercise.getGoalValue() <= updatedValue) {
            updateActiveExerciseForSkill(exercise);
        }
    }

    private void swapActiveExerciseForSkill(Exercise exercise) {
        for (Map.Entry<Skill, Exercise> e : activeExercisesForSkills.entrySet()) {
            if (e.getKey().getExerciseProgram().getExercises().contains(exercise)) {
                e.setValue(exercise);
                break;
            }
        }
    }

    private void updateActiveExerciseForSkill(Exercise exercise) {
        Exercise nextExerciseInProgression = null;
        for (Map.Entry<Skill, Exercise> e : activeExercisesForSkills.entrySet()) {
            if (e.getValue().equals(exercise)) {
                nextExerciseInProgression = e.getKey().getNextExerciseInProgression(e.getValue());
                e.setValue(nextExerciseInProgression);
                break;
            }
        }
        currentExerciseStats.put(nextExerciseInProgression, nextExerciseInProgression.getMinimalValue());
    }
}
