package org.pushapp;

import org.junit.jupiter.api.Test;
import org.pushapp.model.skill.Exercise;
import org.pushapp.model.training.ExerciseResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.user.ProgressInfo;
import org.pushapp.model.user.User;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserTests extends TestBase {

    @Test
    public void when_userAddedSkillsToLearn_then_profileIsUpdatedWithDefaultSkillLevel() {
        User newUser = new User(2L, "Steve");
        pushAppSystem.learnNewSkills(newUser, skillsToTrain);

        ProgressInfo progressInfo = pushAppSystem.viewProgress(newUser, skillsToTrain);
        assertEquals(2,
                pushAppSystem.viewProgress(newUser, skillsToTrain).getSkillsInProgress().size());
        System.out.println(progressInfo.toString());
    }

    @Test
    public void when_userRequestedTrainingSession_then_generateTrainingSession() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        List<Exercise> trainingExercises = trainingSession.getTrainingExercises();
        assertEquals(2, trainingExercises.size());
    }

    @Test
    public void when_userFinishedTrainingSession_then_updateUserProgress() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        for (Exercise e : trainingSession.getTrainingExercises()) {
            trainingSession.submitExerciseResult(new ExerciseResult(e.getExerciseId(), 10));
        }

        TrainingResult trainingResult = pushAppSystem.processTrainingSessionResults(user, trainingSession);
        ProgressInfo progressInfo = pushAppSystem.viewProgress(user, skillsToTrain);
        Map<String, Integer> exerciseStats = progressInfo.getExerciseStats();

        assertEquals(10, exerciseStats.get("Wall Push-ups"));
        assertEquals(10, exerciseStats.get("assistedHoldOnBars"));
    }

    @Test
    public void when_userFinishedTrainingSessionAndLeveledUpSkill_then_updateUserProgressAndChangeActiveExercise() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        for (Exercise e : trainingSession.getTrainingExercises()) {
            trainingSession.submitExerciseResult(new ExerciseResult(e.getExerciseId(), 31));
        }

        TrainingResult trainingResult = pushAppSystem.processTrainingSessionResults(user, trainingSession);
        ProgressInfo progressInfo = pushAppSystem.viewProgress(user, skillsToTrain);

        Map<String, Integer> exerciseStats = progressInfo.getExerciseStats();
        assertTrue(exerciseStats.containsKey("Knee Push-ups"));
        assertEquals(31, exerciseStats.get("assistedHoldOnBars"));
    }

//    @Test
//    public void when_userRequestedEvaluation_then_generateEvaluationSession() {
//        TrainingSession trainingSession = trainingService.generateEvaluationSession(user, skillsToTrain);
//    }
}
