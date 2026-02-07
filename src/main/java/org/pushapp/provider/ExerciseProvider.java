package org.pushapp.provider;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;

import java.util.List;

public interface ExerciseProvider {

    void addExercise(Exercise exercise);
    List<Exercise> getBeginnerExercises(Skill skill);
    List<Exercise> getMasterExercises(Skill skill);
    List<Exercise> getNextExercisesInProgression(Exercise exercise);
    List<Exercise> getMainExerciseProgression(Skill skills);
}
