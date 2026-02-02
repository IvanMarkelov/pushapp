package org.pushapp;

import org.junit.jupiter.api.Test;
import org.pushapp.model.skill.Exercise;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SkillTest extends TestBase {

    @Test
    public void when_skillProgresses_then_returnNextSetOfExercises() {
        Exercise beginnerExercise = pushUps.getBeginnerExercise();
        Exercise nextExercise = pushUps.getNextExerciseInProgression(beginnerExercise);
        assertEquals("Knee Push-ups", nextExercise.getTitle());
    }
}
