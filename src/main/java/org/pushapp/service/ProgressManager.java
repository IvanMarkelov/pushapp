package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.user.ProgressInfo;
import org.pushapp.model.user.User;
import org.pushapp.model.user.UserExerciseProgress;
import org.pushapp.provider.ProgressProvider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProgressManager {

    private final ProgressProvider progressProvider;

    public ProgressManager(ProgressProvider progressProvider) {
        this.progressProvider = progressProvider;
    }

    public void addNewSkillsToProgress(User user, List<Exercise> beginnerExercises) {
        List<UserExerciseProgress> initialUserExerciseProgress = new ArrayList<>();
        for (Exercise exercise : beginnerExercises) {
            initialUserExerciseProgress.add(new UserExerciseProgress(user, exercise));
        }
        progressProvider.addProgress(user, initialUserExerciseProgress);
    }

    public void updateProgress(User user, TrainingResult result) {
        List<UserExerciseProgress> updatedExercises = new ArrayList<>();
        for (Map.Entry<Exercise, Integer> updated : result.getUpdated().entrySet()) {
            Exercise exercise = updated.getKey();
            Integer achievedAmount = updated.getValue();
            updatedExercises.add(new UserExerciseProgress(user, exercise,
                    exercise.getRequiredValue() <= achievedAmount, achievedAmount));
        }
        progressProvider.updateProgress(user, updatedExercises);

        List<UserExerciseProgress> unlockedExercises = new ArrayList<>();
        for (Exercise unlocked : result.getUnlocked()) {
            unlockedExercises.add(new UserExerciseProgress(user, unlocked));
        }
        if (unlockedExercises.isEmpty()) return;
        progressProvider.addProgress(user, unlockedExercises);
    }

    public void addEvaluationResults(User user, TrainingResult result) {
        List<UserExerciseProgress> updatedExercises = new ArrayList<>();
        for (Map.Entry<Exercise, Integer> updated : result.getUpdated().entrySet()) {
            Exercise exercise = updated.getKey();
            Integer achievedAmount = updated.getValue();
            updatedExercises.add(new UserExerciseProgress(user, exercise,
                    exercise.getRequiredValue() <= achievedAmount, achievedAmount));
        }
        progressProvider.deleteProgressForSkill(user, updatedExercises);
        progressProvider.addProgress(user, updatedExercises);
    }

    public ProgressInfo viewProgress(User user, List<Skill> skills) {
        ProgressInfo progressInfo = new ProgressInfo();
        for (Skill skill : skills) {
            List<UserExerciseProgress> exerciseProgress = progressProvider.getExerciseProgress(user, skill.getExercises());
            for (UserExerciseProgress uep : exerciseProgress) {
                progressInfo.addProgress(skill.getName(), uep.getExercise().getTitle(), uep.getValue());
            }
        }
        return progressInfo;
    }

    public Map<Exercise, Integer> getCurrentUserExercisesForSkills(User user, List<Skill> skills) {
        List<UserExerciseProgress> progressOnActiveExercises = progressProvider.getProgressOnActiveExercises(user, skills);
        Map<Exercise, Integer> result = new HashMap<>();
        for (UserExerciseProgress uep : progressOnActiveExercises) {
            result.put(uep.getExercise(), uep.getValue());
        }
        return result;
    }
}
