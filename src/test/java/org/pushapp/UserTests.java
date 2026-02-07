package org.pushapp;

import org.junit.jupiter.api.Test;
import org.pushapp.model.skill.Exercise;
import org.pushapp.model.training.ExerciseResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.session.EvaluationSession;
import org.pushapp.model.training.session.TrainingSession;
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
        List<Exercise> trainingExercises = trainingSession.getTrainingExercises().keySet().stream().toList();
        assertEquals(2, trainingExercises.size());
    }

    @Test
    public void when_userFinishedTrainingSession_then_updateUserProgress() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        for (Exercise e : trainingSession.getTrainingExercises().keySet()) {
            int repsNumber = trainingSession.getTrainingExercises().get(e) + 2;
            trainingSession.submitExerciseResult(e, new ExerciseResult(e, repsNumber));
        }

        TrainingResult trainingResult = pushAppSystem.processTrainingSessionResults(user, trainingSession);
        ProgressInfo progressInfo = pushAppSystem.viewProgress(user, skillsToTrain);
        Map<String, Integer> exerciseStats = progressInfo.getExerciseStats();

        assertEquals(10, exerciseStats.get("Wall Push-ups"));
        assertEquals(32, exerciseStats.get("Assisted Hold On Bars"));
    }

    @Test
    public void when_userFinishedTrainingSessionAndLeveledUpSkill_then_updateUserProgressAndChangeActiveExercise() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        for (Exercise e : trainingSession.getTrainingExercises().keySet()) {
            int repsNumber = trainingSession.getTrainingExercises().get(e) + 23;
            trainingSession.submitExerciseResult(e, new ExerciseResult(e, repsNumber));
        }

        TrainingResult trainingResult = pushAppSystem.processTrainingSessionResults(user, trainingSession);
        ProgressInfo progressInfo = pushAppSystem.viewProgress(user, skillsToTrain);

        Map<String, Integer> exerciseStats = progressInfo.getExerciseStats();
        assertTrue(exerciseStats.containsKey("Knee Push-ups"));
        assertEquals(53, exerciseStats.get("Assisted Hold On Bars"));
    }

    @Test
    public void when_userRequestedEvaluation_then_correctlyEvaluateSessionResults() {
        EvaluationSession evaluationSession = pushAppSystem.createEvaluationSession(user, skillsToTrain);
        for (List<Exercise> ep : evaluationSession.getExerciseProgressions()) {
            int achievedReps = 7;
            for (int i = ep.size() - 1; i >= 0; i--) {
                Exercise currentExercise = ep.get(i);
                int minRepsNeeded = currentExercise.getMinimalValue();
                if (i != 0 && minRepsNeeded > achievedReps) {
                    achievedReps++;
                } else {
                    ExerciseResult exerciseResult = new ExerciseResult(currentExercise, Math.max(achievedReps, minRepsNeeded));
                    evaluationSession.submitExerciseResult(currentExercise, exerciseResult);
                    break;
                }
            }
        }
        TrainingResult trainingResult = pushAppSystem.processEvaluationSessionResults(user, evaluationSession);
        ProgressInfo progressInfo = pushAppSystem.viewProgress(user, skillsToTrain);

        Map<String, Integer> exerciseStats = progressInfo.getExerciseStats();
        assertEquals(8, exerciseStats.get("Knee Push-ups"));
        assertEquals(8, exerciseStats.get("Assisted Dips"));
        System.out.println(progressInfo);
    }
    @Test
    public void when_userRequestedEvaluationAndResultsAreBellowMinimal_then_assignBeginnerExercises() {
        EvaluationSession evaluationSession = pushAppSystem.createEvaluationSession(user, skillsToTrain);
        for (List<Exercise> ep : evaluationSession.getExerciseProgressions()) {
            int achievedReps = 3;
            for (int i = ep.size() - 1; i >= 0; i--) {
                Exercise currentExercise = ep.get(i);
                achievedReps++;
                int minRepsNeeded = currentExercise.getMinimalValue();
                if (i != 0 && minRepsNeeded > achievedReps) {
                    achievedReps++;
                } else {
                    ExerciseResult exerciseResult = new ExerciseResult(currentExercise, Math.max(achievedReps, minRepsNeeded));
                    evaluationSession.submitExerciseResult(currentExercise, exerciseResult);
                    break;
                }
            }
        }
        TrainingResult trainingResult = pushAppSystem.processTrainingSessionResults(user, evaluationSession);
        ProgressInfo progressInfo = pushAppSystem.viewProgress(user, skillsToTrain);
        Map<String, Integer> exerciseStats = progressInfo.getExerciseStats();
        assertEquals(8, exerciseStats.get("Wall Push-ups"));
        assertEquals(30, exerciseStats.get("Assisted Hold On Bars"));
        System.out.println(progressInfo);
    }
}
