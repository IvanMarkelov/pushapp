package org.pushapp.provider;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;

import java.util.List;

public interface ExerciseProvider {

    void addExercise(Exercise exercise);
    List<Exercise> getLowestDifficultyExercisesForSkill(Skill skill);
    List<Exercise> getHighestDifficultyExercisesForSkill(Skill skill);
    List<Exercise> getMainExercisesForSkill(Skill skills);
    List<Exercise> getLowerDifficultyExercises(Exercise exercise);
    List<Exercise> getHigherDifficultyExercises(Exercise exercise);
}
