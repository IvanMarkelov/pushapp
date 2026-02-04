package org.pushapp.model.skill;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class ExerciseProgram {

    private long exerciseProgramId;
    private List<Exercise> exercises;

    public Exercise getBeginnerExercise() {
        if (exercises.isEmpty()) throw new RuntimeException("List of exercises should not be empty!");
        return exercises.get(0);
    }

    public Exercise getMasterExercise() {
        if (exercises.isEmpty()) throw new RuntimeException("List of exercises should not be empty!");
        return exercises.get(exercises.size() - 1);
    }

    public Exercise getNextExercise(Exercise exercise) {
        int currentLevel = exercises.indexOf(exercise);
        int nextLevel = currentLevel + 1;
        if (nextLevel < exercises.size()) {
            return exercises.get(nextLevel);
        }
        System.out.println("Max level reached, congratulations!");
        return exercise;
    }

    public Exercise getPreviousExercise(Exercise exercise) {
        int currentLevel = exercises.indexOf(exercise);
        int prevLevel = currentLevel - 1;
        if (prevLevel >= 0) {
            return exercises.get(prevLevel);
        }
        System.out.println("This is the lowest level possible");
        return exercise;
    }
}
