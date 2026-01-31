package org.pushapp.model.user;

import org.pushapp.model.Exercise;
import org.pushapp.model.Skill;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Profile {

    private Map<Exercise, Integer> currentReps;
    private Map<Skill, Set<Exercise>> activeExercises;

    public int getRepsForExercise(Exercise exercise) {
        return currentReps.get(exercise);
    }

    public Set<Exercise> getActiveExercises(Skill skill) {
        return activeExercises.get(skill);
    }

}
