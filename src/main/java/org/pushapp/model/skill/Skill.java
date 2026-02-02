package org.pushapp.model.skill;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public class Skill {

    private long skillId;
    @Getter
    private String name;
    private ExerciseProgram exerciseProgram;


    public Exercise getBeginnerExercise() {
        return exerciseProgram.getBeginnerExercise();
    }

    public Exercise getNextExerciseInProgression(Exercise exercise) {
        return exerciseProgram.getNextExercise(exercise);
    }

    public Exercise getPreviousExerciseInProgression(Exercise exercise) {
        return exerciseProgram.getPreviousExercise(exercise);
    }
}
